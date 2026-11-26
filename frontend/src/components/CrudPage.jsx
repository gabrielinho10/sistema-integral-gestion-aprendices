
import { useEffect, useState } from "react";
import api from "../api/api";

import {
  Alert,
  Box,
  Button,
  Dialog,
  DialogActions,
  DialogContent,
  DialogTitle,
  IconButton,
  MenuItem,
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  TextField,
  Typography,
  CircularProgress,
} from "@mui/material";

import AddIcon from "@mui/icons-material/Add";
import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";

export default function CrudPage({
  titulo,
  endpoint,
  campos,
  columnas,
}) {
  const [registros, setRegistros] = useState([]);
  const [formulario, setFormulario] = useState({});
  const [abierto, setAbierto] = useState(false);
  const [editando, setEditando] = useState(null);
  const [error, setError] = useState("");
  const [cargando, setCargando] = useState(false);
  const [guardando, setGuardando] = useState(false);

  // ==========================================
  // CONSULTAR REGISTROS
  // ==========================================

  const cargarRegistros = async () => {
    try {
      setCargando(true);

      const respuesta = await api.get(endpoint);

      setRegistros(
        Array.isArray(respuesta.data) ? respuesta.data : []
      );

      setError("");
    } catch (err) {
      console.error("Error al consultar:", err);
      console.error("Respuesta:", err.response?.data);

      setError(
        err.response?.data?.message ||
        "No fue posible consultar los registros. Verifica que el backend esté activo."
      );
    } finally {
      setCargando(false);
    }
  };

  useEffect(() => {
    cargarRegistros();
  }, [endpoint]);

  // ==========================================
  // ABRIR FORMULARIO NUEVO
  // ==========================================

  const abrirNuevo = () => {
    const valoresIniciales = {};

    campos.forEach((campo) => {
      valoresIniciales[campo.nombre] =
        campo.valorInicial ?? "";
    });

    setFormulario(valoresIniciales);
    setEditando(null);
    setError("");
    setAbierto(true);
  };

  // ==========================================
  // ABRIR FORMULARIO DE EDICIÓN
  // ==========================================

  const abrirEditar = (registro) => {
    const valores = {};

    campos.forEach((campo) => {
      valores[campo.nombre] =
        registro[campo.nombre] ?? "";
    });

    setFormulario(valores);
    setEditando(registro.id);
    setError("");
    setAbierto(true);
  };

  // ==========================================
  // CAPTURAR CAMBIOS DEL FORMULARIO
  // ==========================================

  const cambiarCampo = (nombre, valor) => {
    setFormulario((anterior) => ({
      ...anterior,
      [nombre]: valor,
    }));
  };

  // ==========================================
  // GUARDAR O ACTUALIZAR REGISTRO
  // ==========================================

  const guardar = async () => {
    try {
      setError("");

      // Validar campos obligatorios
      for (const campo of campos) {
        const valor = formulario[campo.nombre];

        if (
          campo.requerido &&
          (
            valor === null ||
            valor === undefined ||
            String(valor).trim() === ""
          )
        ) {
          setError(
            `El campo ${campo.etiqueta} es obligatorio.`
          );
          return;
        }
      }

      setGuardando(true);

      // Construir objeto para enviar al backend
      const datos = {};

      campos.forEach((campo) => {
        let valor = formulario[campo.nombre];

        // Campos vacíos
        if (valor === "") {
          valor = null;
        }

        // Campos numéricos
        else if (campo.tipo === "number") {
          valor = Number(valor);
        }

        // Campos booleanos y selectores booleanos
        else if (
          campo.tipo === "boolean" ||
          (
            campo.tipo === "select" &&
            campo.opciones?.some(
              (opcion) =>
                typeof opcion.valor === "boolean"
            )
          )
        ) {
          valor = valor === true || valor === "true";
        }

        datos[campo.nombre] = valor;
      });

      console.log(
        "Datos enviados al backend:",
        datos
      );

      // Crear o actualizar
      if (editando !== null) {
        await api.put(
          `${endpoint}/${editando}`,
          datos
        );

        console.log("Registro actualizado correctamente");
      } else {
        await api.post(endpoint, datos);

        console.log("Registro creado correctamente");
      }

      // Cerrar formulario y actualizar tabla
      setAbierto(false);
      setFormulario({});
      setEditando(null);
      setError("");

      await cargarRegistros();

    } catch (err) {
      console.error("Error al guardar:", err);

      console.error(
        "Respuesta del servidor:",
        err.response?.data
      );

      const mensaje =
        err.response?.data?.message ||
        err.response?.data?.error ||
        err.message ||
        "Error desconocido al guardar.";

      setError(
        `No fue posible guardar el registro: ${mensaje}`
      );

    } finally {
      setGuardando(false);
    }
  };

  // ==========================================
  // ELIMINAR REGISTRO
  // ==========================================

  const eliminar = async (id) => {
    const confirmar = window.confirm(
      "¿Estás seguro de que deseas eliminar este registro?"
    );

    if (!confirmar) return;

    try {
      setError("");

      await api.delete(`${endpoint}/${id}`);

      await cargarRegistros();

    } catch (err) {
      console.error("Error al eliminar:", err);
      console.error("Respuesta:", err.response?.data);

      setError(
        err.response?.data?.message ||
        "No fue posible eliminar el registro. Puede estar relacionado con otros datos."
      );
    }
  };

  // ==========================================
  // INTERFAZ DEL COMPONENTE
  // ==========================================

  return (
    <Box>

      {/* ENCABEZADO */}

      <Box
        sx={{
          display: "flex",
          justifyContent: "space-between",
          alignItems: "center",
          flexWrap: "wrap",
          gap: 2,
          mb: 3,
        }}
      >
        <Box>
          <Typography
            variant="h4"
            fontWeight="bold"
            color="primary"
          >
            {titulo}
          </Typography>

          <Typography color="text.secondary">
            Administración de {titulo.toLowerCase()}
          </Typography>
        </Box>

        <Button
          variant="contained"
          startIcon={<AddIcon />}
          onClick={abrirNuevo}
        >
          Nuevo registro
        </Button>
      </Box>

      {/* MENSAJES DE ERROR */}

      {error && (
        <Alert
          severity="error"
          sx={{ mb: 2 }}
          onClose={() => setError("")}
        >
          {error}
        </Alert>
      )}

      {/* TABLA DE REGISTROS */}

      <TableContainer
        component={Paper}
        sx={{ borderRadius: 3 }}
      >
        <Table>

          <TableHead
            sx={{ backgroundColor: "#EAF1F8" }}
          >
            <TableRow>
              {columnas.map((columna) => (
                <TableCell key={columna.nombre}>
                  <strong>{columna.etiqueta}</strong>
                </TableCell>
              ))}

              <TableCell align="center">
                <strong>Acciones</strong>
              </TableCell>
            </TableRow>
          </TableHead>

          <TableBody>

            {cargando ? (
              <TableRow>
                <TableCell
                  colSpan={columnas.length + 1}
                  align="center"
                >
                  <CircularProgress size={28} />
                  <Typography sx={{ mt: 1 }}>
                    Cargando registros...
                  </Typography>
                </TableCell>
              </TableRow>
            ) : registros.length === 0 ? (
              <TableRow>
                <TableCell
                  colSpan={columnas.length + 1}
                  align="center"
                >
                  No hay registros disponibles.
                </TableCell>
              </TableRow>
            ) : (
              registros.map((registro) => (
                <TableRow
                  key={registro.id}
                  hover
                >
                  {columnas.map((columna) => (
                    <TableCell key={columna.nombre}>
                      {columna.formatear
                        ? columna.formatear(
                            registro[columna.nombre]
                          )
                        : String(
                            registro[columna.nombre] ?? ""
                          )}
                    </TableCell>
                  ))}

                  <TableCell align="center">

                    <IconButton
                      color="primary"
                      onClick={() => abrirEditar(registro)}
                      title="Editar"
                    >
                      <EditIcon />
                    </IconButton>

                    <IconButton
                      color="error"
                      onClick={() => eliminar(registro.id)}
                      title="Eliminar"
                    >
                      <DeleteIcon />
                    </IconButton>

                  </TableCell>
                </TableRow>
              ))
            )}

          </TableBody>
        </Table>
      </TableContainer>

      {/* FORMULARIO */}

      <Dialog
        open={abierto}
        onClose={() => {
          if (!guardando) {
            setAbierto(false);
          }
        }}
        fullWidth
        maxWidth="sm"
      >
        <DialogTitle>
          {editando !== null
            ? "Editar registro"
            : "Registrar"}: {titulo}
        </DialogTitle>

        <DialogContent>

          <Box
            sx={{
              display: "grid",
              gap: 2,
              pt: 2,
            }}
          >

            {campos.map((campo) => (
              <TextField
                key={campo.nombre}
                label={campo.etiqueta}
                type={
                  campo.tipo === "date"
                    ? "date"
                    : campo.tipo === "number"
                    ? "number"
                    : "text"
                }
                value={formulario[campo.nombre] ?? ""}
                onChange={(e) =>
                  cambiarCampo(
                    campo.nombre,
                    e.target.value
                  )
                }
                required={campo.requerido || false}
                select={campo.tipo === "select"}
                multiline={campo.tipo === "textarea"}
                minRows={
                  campo.tipo === "textarea"
                    ? 3
                    : undefined
                }
                InputLabelProps={
                  campo.tipo === "date"
                    ? { shrink: true }
                    : undefined
                }
                inputProps={
                  campo.tipo === "number"
                    ? {
                        min: campo.min,
                        max: campo.max,
                        step: campo.step || "any",
                      }
                    : undefined
                }
                fullWidth
              >

                {campo.tipo === "select" &&
                  campo.opciones?.map((opcion) => (
                    <MenuItem
                      key={String(opcion.valor)}
                      value={opcion.valor}
                    >
                      {opcion.etiqueta}
                    </MenuItem>
                  ))}

              </TextField>
            ))}

          </Box>

        </DialogContent>

        {/* BOTONES DEL FORMULARIO */}

        <DialogActions sx={{ p: 2 }}>

          <Button
            onClick={() => setAbierto(false)}
            color="inherit"
            disabled={guardando}
          >
            Cancelar
          </Button>

          <Button
            variant="contained"
            onClick={guardar}
            disabled={guardando}
          >
            {guardando
              ? "Guardando..."
              : "Guardar"}
          </Button>

        </DialogActions>
      </Dialog>

    </Box>
  );
}
