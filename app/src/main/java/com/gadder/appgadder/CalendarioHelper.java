package com.gadder.appgadder;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CalendarioHelper extends LinearLayout {

    private TextView mesAnioTextView;
    private GridView diasSemanaGridView;
    private GridView calendarioGridView;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    private List<Date> diasDelMes;
    private ArrayAdapter<String> adapter;
    private OnDateSelectedListener dateSelectedListener;
    private List<String> fechasConEventos;

    public CalendarioHelper(Context context) {
        super(context);
        init(context);
    }

    public CalendarioHelper(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        setOrientation(VERTICAL);

        // Inflar el layout XML
        LayoutInflater.from(context).inflate(R.layout.calendario, this, true);

        // Obtener referencias desde XML
        mesAnioTextView = findViewById(R.id.mesAnioTextView);
        diasSemanaGridView = findViewById(R.id.diasSemanaGridView);
        calendarioGridView = findViewById(R.id.calendarioGridView);
        TextView btnAnterior = findViewById(R.id.btnAnterior);
        TextView btnHoy = findViewById(R.id.btnHoy);
        TextView btnSiguiente = findViewById(R.id.btnSiguiente);

        // Inicializar componentes
        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("MMMM yyyy", new Locale("es", "ES"));
        fechasConEventos = new ArrayList<>();

        // Configurar días de la semana
        configurarDiasSemana();

        // Configurar listeners
        mesAnioTextView.setOnClickListener(v -> mostrarSelectorMesAnio());
        btnAnterior.setOnClickListener(v -> {
            calendar.add(Calendar.MONTH, -1);
            actualizarCalendario();
        });
        btnHoy.setOnClickListener(v -> {
            calendar = Calendar.getInstance();
            actualizarCalendario();
        });
        btnSiguiente.setOnClickListener(v -> {
            calendar.add(Calendar.MONTH, 1);
            actualizarCalendario();
        });

        actualizarCalendario();
    }

    private void configurarDiasSemana() {
        String[] diasSemana = {"DO", "LU", "MA", "MI", "JU", "VI", "SA"};
        ArrayAdapter<String> adapterDiasSemana = new ArrayAdapter<String>(getContext(), R.layout.item_dia_semana, diasSemana) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView textView;

                if (convertView == null) {
                    textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.item_dia_semana, parent, false);
                } else {
                    textView = (TextView) convertView;
                }

                textView.setText(getItem(position));
                return textView;
            }
        };

        diasSemanaGridView.setAdapter(adapterDiasSemana);
        diasSemanaGridView.setEnabled(false);
    }

    private void mostrarSelectorMesAnio() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Seleccionar Mes y Año");

        View dialogView = View.inflate(getContext(), R.layout.selector, null);
        builder.setView(dialogView);

        // Configurar spinners para mes y año
        android.widget.Spinner spinnerMes = dialogView.findViewById(R.id.spinnerMes);
        android.widget.Spinner spinnerAnio = dialogView.findViewById(R.id.spinnerAnio);

        // Configurar meses
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        ArrayAdapter<String> adapterMes = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, meses);
        adapterMes.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMes.setAdapter(adapterMes);
        spinnerMes.setSelection(calendar.get(Calendar.MONTH));

        // Configurar años (desde 2025 hasta 2100)
        List<String> anios = new ArrayList<>();
        int currentYear = calendar.get(Calendar.YEAR);
        int startYear = 2025;
        int endYear = Math.max(currentYear, 2100);

        for (int i = startYear; i <= endYear; i++) {
            anios.add(String.valueOf(i));
        }

        ArrayAdapter<String> adapterAnio = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, anios);
        adapterAnio.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAnio.setAdapter(adapterAnio);

        // Establecer año actual si está en el rango, sino 2025
        if (currentYear >= startYear) {
            spinnerAnio.setSelection(anios.indexOf(String.valueOf(currentYear)));
        } else {
            spinnerAnio.setSelection(0); // 2025
        }

        builder.setPositiveButton("Aceptar", (dialog, which) -> {
            int mesSeleccionado = spinnerMes.getSelectedItemPosition();
            int anioSeleccionado = Integer.parseInt(spinnerAnio.getSelectedItem().toString());

            calendar.set(Calendar.YEAR, anioSeleccionado);
            calendar.set(Calendar.MONTH, mesSeleccionado);
            calendar.set(Calendar.DAY_OF_MONTH, 1);

            actualizarCalendario();
        });

        builder.setNegativeButton("Cancelar", null);

        builder.show();
    }

    private void actualizarCalendario() {
        // Actualizar texto del mes y año
        mesAnioTextView.setText(dateFormat.format(calendar.getTime()));

        // Generar dias del mes
        generarDiasDelMes();

        // Adapter personalizado
        adapter = new ArrayAdapter<String>(getContext(), R.layout.item_dia_calendario, obtenerDiasComoTexto()) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView textView;

                if (convertView == null) {
                    textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.item_dia_calendario, parent, false);
                } else {
                    textView = (TextView) convertView;
                }

                // Obtener la fecha correspondiente
                Date fecha = diasDelMes.get(position);
                Calendar cal = Calendar.getInstance();
                cal.setTime(fecha);

                // Verificar si es el dia actual
                Calendar hoy = Calendar.getInstance();
                boolean esHoy = cal.get(Calendar.YEAR) == hoy.get(Calendar.YEAR) &&
                        cal.get(Calendar.MONTH) == hoy.get(Calendar.MONTH) &&
                        cal.get(Calendar.DAY_OF_MONTH) == hoy.get(Calendar.DAY_OF_MONTH);

                // Verificar si es fin de semana
                boolean esFinDeSemana = cal.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY ||
                        cal.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY;

                // Verificar si tiene eventos
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                String fechaStr = sdf.format(fecha);
                boolean tieneEventos = fechasConEventos.contains(fechaStr);

                // Aplicar estilos usando recursos
                aplicarEstiloDia(textView, esHoy, tieneEventos, esFinDeSemana);

                // Establecer texto
                String diaTexto = getItem(position);
                textView.setText(diaTexto);
                textView.setTag(fechaStr); // Guardar la fecha como tag para referencia

                return textView;
            }
        };

        calendarioGridView.setAdapter(adapter);

        // Configurar listener para seleccion de fecha
        calendarioGridView.setOnItemClickListener((parent, view, position, id) -> {
            Date fechaSeleccionada = diasDelMes.get(position);
            Calendar cal = Calendar.getInstance();
            cal.setTime(fechaSeleccionada);

            // Verificar que la fecha sea 2025 o posterior
            if (cal.get(Calendar.YEAR) >= 2025) {
                if (dateSelectedListener != null) {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    String fechaStr = sdf.format(fechaSeleccionada);
                    dateSelectedListener.onDateSelected(fechaStr);
                }
            } else {
                // Mostrar mensaje si la fecha es anterior a 2025
                new AlertDialog.Builder(getContext())
                        .setTitle("Fecha no válida")
                        .setMessage("Solo se pueden seleccionar fechas del año 2025 en adelante.")
                        .setPositiveButton("Aceptar", null)
                        .show();
            }
        });
    }

    private void aplicarEstiloDia(TextView textView, boolean esHoy, boolean tieneEventos, boolean esFinDeSemana) {
        if (esHoy) {
            textView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.color_dia_hoy));
            textView.setTextColor(ContextCompat.getColor(getContext(), R.color.color_texto_dia_hoy));
        } else if (tieneEventos) {
            textView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.color_dia_con_evento));
            textView.setTextColor(ContextCompat.getColor(getContext(), R.color.color_texto_dia_con_evento));
        } else if (esFinDeSemana) {
            textView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparente));
            textView.setTextColor(ContextCompat.getColor(getContext(), R.color.color_texto_fin_semana));
        } else {
            textView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparente));
            textView.setTextColor(ContextCompat.getColor(getContext(), R.color.color_texto_normal));
        }
    }

    private void generarDiasDelMes() {
        diasDelMes = new ArrayList<>();

        Calendar cal = (Calendar) calendar.clone();
        cal.set(Calendar.DAY_OF_MONTH, 1);

        int mes = cal.get(Calendar.MONTH);
        int diaInicioSemana = cal.get(Calendar.DAY_OF_WEEK);

        // Ajustar para que la semana comience en DOMINGO
        // Restar días hasta llegar al domingo anterior
        int offset = diaInicioSemana - Calendar.SUNDAY;
        if (offset < 0) {
            offset += 7; // Si es negativo, sumar 7 días
        }
        cal.add(Calendar.DAY_OF_MONTH, -offset);

        // Generar 42 días (6 semanas)
        while (diasDelMes.size() < 42) {
            diasDelMes.add(cal.getTime());
            cal.add(Calendar.DAY_OF_MONTH, 1);
        }
    }

    private ArrayList<String> obtenerDiasComoTexto() {
        ArrayList<String> diasTexto = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("d", Locale.getDefault());

        for (Date fecha : diasDelMes) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(fecha);

            // Verificar si el dia pertenece al mes actual
            if (cal.get(Calendar.MONTH) == calendar.get(Calendar.MONTH) &&
                    cal.get(Calendar.YEAR) == calendar.get(Calendar.YEAR)) {
                diasTexto.add(sdf.format(fecha));
            } else {
                diasTexto.add("");
            }
        }

        return diasTexto;
    }

    public void setFechasConEventos(List<String> fechas) {
        this.fechasConEventos = fechas;
        actualizarCalendario();
    }

    public void setOnDateSelectedListener(OnDateSelectedListener listener) {
        this.dateSelectedListener = listener;
    }

    public interface OnDateSelectedListener {
        void onDateSelected(String fecha);
    }
}