
import CrudPage from "../components/CrudPage";

export default function Instructores() {
  return (
    <CrudPage
      titulo="Instructores"
      endpoint="/instructores"
      campos={[
        { nombre: "documento", etiqueta: "Documento", requerido: true },
        { nombre: "nombres", etiqueta: "Nombres", requerido: true },
        { nombre: "apellidos", etiqueta: "Apellidos", requerido: true },
        { nombre: "correo", etiqueta: "Correo electrónico", requerido: true },
        { nombre: "especialidad", etiqueta: "Especialidad" },
        {
          nombre: "estado",
          etiqueta: "Estado",
          tipo: "select",
          valorInicial: true,
          opciones: [
            { valor: true, etiqueta: "Activo" },
            { valor: false, etiqueta: "Inactivo" },
          ],
        },
      ]}
      columnas={[
        { nombre: "documento", etiqueta: "Documento" },
        { nombre: "nombres", etiqueta: "Nombres" },
        { nombre: "apellidos", etiqueta: "Apellidos" },
        { nombre: "correo", etiqueta: "Correo" },
        { nombre: "especialidad", etiqueta: "Especialidad" },
        {
          nombre: "estado",
          etiqueta: "Estado",
          formatear: (valor) => valor ? "Activo" : "Inactivo",
        },
      ]}
    />
  );
}
