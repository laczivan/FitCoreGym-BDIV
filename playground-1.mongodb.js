// 0.1 Seleccionar / crear la base de datos fitcoregymdb
use('fitcoregymdb');

// Función auxiliar para calcular fechas dinámicas relativas a hoy
// (garantiza escenarios reales de vigencia sin importar el día de ejecución)
const diasDesdeHoy = (dias) => new Date(Date.now() + dias * 24 * 60 * 60 * 1000);

// Limpieza previa para poder re-ejecutar el script sin duplicados
db.planes.deleteMany({});
db.socios.deleteMany({});
db.rutinas.deleteMany({});

// ============================================================================
// 0.2 Colección: planes (4 membresías base)
// ============================================================================
const resPlanes = db.planes.insertMany([
  {
    nombre: "Plan Básico",
    precio: 350.00,
    duracionDias: 30,
    beneficios: [
      "Acceso a zona de pesas y cardio",
      "Vestidores y regaderas",
      "Evaluación física inicial"
    ],
    activo: true,
    fechaEliminacion: null
  },
  {
    nombre: "Plan Plus",
    precio: 550.00,
    duracionDias: 30,
    beneficios: [
      "Acceso total a zona de pesas y cardio",
      "Clases grupales ilimitadas (Spinning, Funcional, Yoga)",
      "Vestidores, regaderas y locker diario",
      "Evaluación física mensual"
    ],
    activo: true,
    fechaEliminacion: null
  },
  {
    nombre: "Plan VIP",
    precio: 850.00,
    duracionDias: 30,
    beneficios: [
      "Acceso 24/7 a todas las instalaciones",
      "Entrenador personal asignado",
      "Plan nutricional y rutina personalizada",
      "Acceso a sauna, vapor y estacionamiento",
      "Un invitado gratis los fines de semana"
    ],
    activo: true,
    fechaEliminacion: null
  },
  {
    nombre: "Plan Trimestral",
    precio: 1450.00,
    duracionDias: 90,
    beneficios: [
      "Acceso total por 90 días continuos",
      "Clases grupales ilimitadas",
      "Seguimiento de progreso cada 30 días",
      "Descuento preferencial en renovación"
    ],
    activo: true,
    fechaEliminacion: null
  }
]);

// Guardamos los _id reales como String para vincularlos de forma limpia con Spring Data
const planBasicoId = resPlanes.insertedIds[0].toString();
const planPlusId = resPlanes.insertedIds[1].toString();
const planVipId = resPlanes.insertedIds[2].toString();
const planTrimestralId = resPlanes.insertedIds[3].toString();

// ============================================================================
// 0.3 Colección: socios (6 registros con membresiaActual e historialPagos)
// Escenarios: 3 vigentes, 2 prontas a vencer (próximos 7 días) y 1 vencida
// ============================================================================
const resSocios = db.socios.insertMany([
  {
    matricula: "FCG-001",
    nombre: "Sofía Ramírez Mendoza",
    correo: "sofia.ramirez@correo.com",
    telefono: "4151023456",
    membresiaActual: {
      planId: planVipId,
      nombrePlan: "Plan VIP",
      precioPagado: 850.00,
      fechaInicio: diasDesdeHoy(-10),
      fechaVencimiento: diasDesdeHoy(20), // Vigente
      estado: "Vigente"
    },
    historialPagos: [
      {
        fechaPago: diasDesdeHoy(-40),
        monto: 850.00,
        metodoPago: "Tarjeta",
        planNombre: "Plan VIP"
      },
      {
        fechaPago: diasDesdeHoy(-10),
        monto: 850.00,
        metodoPago: "Transferencia",
        planNombre: "Plan VIP"
      }
    ],
    activo: true,
    fechaEliminacion: null
  },
  {
    matricula: "FCG-002",
    nombre: "Diego Hernández Cruz",
    correo: "diego.hernandez@correo.com",
    telefono: "4151098765",
    membresiaActual: {
      planId: planPlusId,
      nombrePlan: "Plan Plus",
      precioPagado: 550.00,
      fechaInicio: diasDesdeHoy(-5),
      fechaVencimiento: diasDesdeHoy(25), // Vigente
      estado: "Vigente"
    },
    historialPagos: [
      {
        fechaPago: diasDesdeHoy(-5),
        monto: 550.00,
        metodoPago: "Efectivo",
        planNombre: "Plan Plus"
      }
    ],
    activo: true,
    fechaEliminacion: null
  },
  {
    matricula: "FCG-003",
    nombre: "Valeria Morales Ortiz",
    correo: "valeria.morales@correo.com",
    telefono: "4151145678",
    membresiaActual: {
      planId: planTrimestralId,
      nombrePlan: "Plan Trimestral",
      precioPagado: 1450.00,
      fechaInicio: diasDesdeHoy(-15),
      fechaVencimiento: diasDesdeHoy(75), // Vigente
      estado: "Vigente"
    },
    historialPagos: [
      {
        fechaPago: diasDesdeHoy(-15),
        monto: 1450.00,
        metodoPago: "Tarjeta",
        planNombre: "Plan Trimestral"
      }
    ],
    activo: true,
    fechaEliminacion: null
  },
  {
    matricula: "FCG-004",
    nombre: "Mateo López Vargas",
    correo: "mateo.lopez@correo.com",
    telefono: "4151203344",
    membresiaActual: {
      planId: planBasicoId,
      nombrePlan: "Plan Básico",
      precioPagado: 350.00,
      fechaInicio: diasDesdeHoy(-26),
      fechaVencimiento: diasDesdeHoy(4), // Pronta a vencer (en 4 días)
      estado: "Vigente"
    },
    historialPagos: [
      {
        fechaPago: diasDesdeHoy(-56),
        monto: 350.00,
        metodoPago: "Efectivo",
        planNombre: "Plan Básico"
      },
      {
        fechaPago: diasDesdeHoy(-26),
        monto: 350.00,
        metodoPago: "Efectivo",
        planNombre: "Plan Básico"
      }
    ],
    activo: true,
    fechaEliminacion: null
  },
  {
    matricula: "FCG-005",
    nombre: "Camila Torres Jiménez",
    correo: "camila.torres@correo.com",
    telefono: "4151278899",
    membresiaActual: {
      planId: planPlusId,
      nombrePlan: "Plan Plus",
      precioPagado: 550.00,
      fechaInicio: diasDesdeHoy(-28),
      fechaVencimiento: diasDesdeHoy(2), // Pronta a vencer (en 2 días)
      estado: "Vigente"
    },
    historialPagos: [
      {
        fechaPago: diasDesdeHoy(-28),
        monto: 550.00,
        metodoPago: "Transferencia",
        planNombre: "Plan Plus"
      }
    ],
    activo: true,
    fechaEliminacion: null
  },
  {
    matricula: "FCG-006",
    nombre: "Alejandro Castillo Ruiz",
    correo: "alejandro.castillo@correo.com",
    telefono: "4151332211",
    membresiaActual: {
      planId: planBasicoId,
      nombrePlan: "Plan Básico",
      precioPagado: 350.00,
      fechaInicio: diasDesdeHoy(-40),
      fechaVencimiento: diasDesdeHoy(-10), // Vencida (hace 10 días)
      estado: "Vencida"
    },
    historialPagos: [
      {
        fechaPago: diasDesdeHoy(-40),
        monto: 350.00,
        metodoPago: "Efectivo",
        planNombre: "Plan Básico"
      }
    ],
    activo: true,
    fechaEliminacion: null
  }
]);

const socioSofiaId = resSocios.insertedIds[0].toString();
const socioDiegoId = resSocios.insertedIds[1].toString();
const socioMateoId = resSocios.insertedIds[3].toString();

// ============================================================================
// 0.4 Colección: rutinas (4 rutinas vinculadas a socios reales con ejercicios)
// ============================================================================
db.rutinas.insertMany([
  {
    socioId: socioSofiaId,
    nombre: "Hipertrofia Tren Superior",
    nivelDificultad: "Avanzado",
    objetivo: "Ganancia de masa muscular en torso",
    ejercicios: [
      { nombre: "Press de banca plano", grupoMuscular: "Pecho", series: 4, repeticiones: "8-10", descansoSegundos: 90 },
      { nombre: "Dominadas lastradas", grupoMuscular: "Espalda", series: 4, repeticiones: "8-10", descansoSegundos: 90 },
      { nombre: "Press militar con mancuernas", grupoMuscular: "Hombro", series: 3, repeticiones: "10-12", descansoSegundos: 60 },
      { nombre: "Curl de bíceps con barra Z", grupoMuscular: "Brazos", series: 3, repeticiones: "12", descansoSegundos: 60 }
    ],
    activa: true,
    fechaEliminacion: null
  },
  {
    socioId: socioSofiaId,
    nombre: "Potencia de Pierna y Core",
    nivelDificultad: "Avanzado",
    objetivo: "Fuerza e hipertrofia en tren inferior",
    ejercicios: [
      { nombre: "Sentadilla libre con barra", grupoMuscular: "Pierna", series: 4, repeticiones: "6-8", descansoSegundos: 120 },
      { nombre: "Peso muerto rumano", grupoMuscular: "Pierna", series: 4, repeticiones: "10", descansoSegundos: 90 },
      { nombre: "Plancha abdominal con disco", grupoMuscular: "Core", series: 3, repeticiones: "45 seg", descansoSegundos: 45 }
    ],
    activa: true,
    fechaEliminacion: null
  },
  {
    socioId: socioDiegoId,
    nombre: "Acondicionamiento Full Body",
    nivelDificultad: "Intermedio",
    objetivo: "Resistencia muscular y quema calórica",
    ejercicios: [
      { nombre: "Press inclinado con mancuernas", grupoMuscular: "Pecho", series: 3, repeticiones: "12", descansoSegundos: 60 },
      { nombre: "Remo con polea baja", grupoMuscular: "Espalda", series: 3, repeticiones: "12", descansoSegundos: 60 },
      { nombre: "Prensa de pierna 45°", grupoMuscular: "Pierna", series: 4, repeticiones: "12-15", descansoSegundos: 75 },
      { nombre: "Elevación de piernas colgado", grupoMuscular: "Core", series: 3, repeticiones: "15", descansoSegundos: 45 }
    ],
    activa: true,
    fechaEliminacion: null
  },
  {
    socioId: socioMateoId,
    nombre: "Adaptación Inicial Gimnasio",
    nivelDificultad: "Principiante",
    objetivo: "Aprendizaje de técnica y acondicionamiento base",
    ejercicios: [
      { nombre: "Press de pecho en máquina", grupoMuscular: "Pecho", series: 3, repeticiones: "12-15", descansoSegundos: 60 },
      { nombre: "Extensión de cuádriceps en máquina", grupoMuscular: "Pierna", series: 3, repeticiones: "15", descansoSegundos: 60 },
      { nombre: "Extensión de tríceps en polea", grupoMuscular: "Brazos", series: 3, repeticiones: "12", descansoSegundos: 45 }
    ],
    activa: true,
    fechaEliminacion: null
  }
]);

// ============================================================================
// 0.5 Creación del usuario fitcoreuser con rol readWrite sobre fitcoregymdb
// ============================================================================
let estadoUsuario = "Ya existía";
if (!db.getUser("fitcoreuser")) {
  db.createUser({
    user: "fitcoreuser",
    pwd: "fitcore1234",
    roles: [{ role: "readWrite", db: "fitcoregymdb" }]
  });
  estadoUsuario = "Creado correctamente";
}

// ============================================================================
// 0.6 Resumen de verificación
// ============================================================================
({
  baseDeDatos: db.getName(),
  totalPlanes: db.planes.countDocuments(),
  totalSocios: db.socios.countDocuments(),
  totalRutinas: db.rutinas.countDocuments(),
  usuarioFitcore: estadoUsuario
});