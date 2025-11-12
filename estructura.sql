-- Activar claves foráneas
PRAGMA foreign_keys = ON;

-- Tabla: CONDOMINIO
CREATE TABLE condominio (
    condominio_id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT,
    direccion TEXT,
    telefono TEXT,
    correo_admin TEXT
);

-- Tabla: USUARIO
CREATE TABLE usuario (
    usuario_id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT,
    contraseña TEXT,
    nombre TEXT,
    apellido TEXT,
    tipo TEXT, -- administrador, propietario, vigilante, etc.
    telefono TEXT,
    correo TEXT
);

-- Tabla: UNIDAD_HABITACIONAL
CREATE TABLE unidad_habitacional (
    unidad_id INTEGER PRIMARY KEY AUTOINCREMENT,
    numero TEXT,
    propietario_id INTEGER,
    condominio_id INTEGER,
    FOREIGN KEY (propietario_id) REFERENCES usuario(usuario_id),
    FOREIGN KEY (condominio_id) REFERENCES condominio(condominio_id)
);

-- Tabla: AVISO
CREATE TABLE aviso (
    aviso_id INTEGER PRIMARY KEY AUTOINCREMENT,
    titulo TEXT,
    contenido TEXT,
    fecha_publicacion TEXT,
    condominio_id INTEGER,
    creado_por INTEGER,
    FOREIGN KEY (condominio_id) REFERENCES condominio(condominio_id),
    FOREIGN KEY (creado_por) REFERENCES usuario(usuario_id)
);

-- Tabla: VISITA
CREATE TABLE visita (
    visita_id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre_visitante TEXT,
    fecha_hora_entrada TEXT,
    fecha_hora_salida TEXT,
    unidad_id INTEGER,
    registrada_por INTEGER,
    FOREIGN KEY (unidad_id) REFERENCES unidad_habitacional(unidad_id),
    FOREIGN KEY (registrada_por) REFERENCES usuario(usuario_id)
);

-- Tabla: MANTENIMIENTO
CREATE TABLE mantenimiento (
    mantenimiento_id INTEGER PRIMARY KEY AUTOINCREMENT,
    tipo TEXT,
    descripcion TEXT,
    fecha_programada TEXT,
    estatus TEXT,
    unidad_id INTEGER,
    condominio_id INTEGER,
    FOREIGN KEY (unidad_id) REFERENCES unidad_habitacional(unidad_id),
    FOREIGN KEY (condominio_id) REFERENCES condominio(condominio_id)
);

-- Tabla: CORREO
CREATE TABLE correo (
    correo_id INTEGER PRIMARY KEY AUTOINCREMENT,
    asunto TEXT,
    contenido TEXT,
    fecha_envio TEXT,
    remitente_id INTEGER,
    destinatario_id INTEGER,
    FOREIGN KEY (remitente_id) REFERENCES usuario(usuario_id),
    FOREIGN KEY (destinatario_id) REFERENCES usuario(usuario_id)
);

-- Tabla: ARCHIVO
CREATE TABLE archivo (
    archivo_id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT,
    aviso_id INTEGER,
    unidad_id INTEGER,
    destinatario_id INTEGER,
    FOREIGN KEY (aviso_id) REFERENCES aviso(aviso_id),
    FOREIGN KEY (unidad_id) REFERENCES unidad_habitacional(unidad_id),
    FOREIGN KEY (destinatario_id) REFERENCES usuario(usuario_id)
);

-- Tabla: PAGO
CREATE TABLE pago (
    pago_id INTEGER PRIMARY KEY AUTOINCREMENT,
    tipo TEXT,
    monto REAL,
    fecha_pago TEXT,
    unidad_id INTEGER,
    FOREIGN KEY (unidad_id) REFERENCES unidad_habitacional(unidad_id)
);

-- Tabla: RESERVA_AREA
CREATE TABLE reserva_area (
    reserva_id INTEGER PRIMARY KEY AUTOINCREMENT,
    area TEXT,
    hora_inicio TEXT,
    hora_fin TEXT,
    usuario_id INTEGER,
    condominio_id INTEGER,
    FOREIGN KEY (usuario_id) REFERENCES usuario(usuario_id),
    FOREIGN KEY (condominio_id) REFERENCES condominio(condominio_id)
);

-- Tabla: BITACORA_ACTIVIDAD
CREATE TABLE bitacora_actividad (
    actividad_id INTEGER PRIMARY KEY AUTOINCREMENT,
    descripcion TEXT,
    fecha TEXT,
    usuario_id INTEGER,
    FOREIGN KEY (usuario_id) REFERENCES usuario(usuario_id)
);

-- Tabla: ARCHIVO_ADJUNTO
CREATE TABLE archivo_adjunto (
    archivo_id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre_archivo TEXT,
    aviso_id INTEGER,
    condominio_id INTEGER,
    FOREIGN KEY (aviso_id) REFERENCES aviso(aviso_id),
    FOREIGN KEY (condominio_id) REFERENCES condominio(condominio_id)
);
