
import CrudPage from "../components/CrudPage";

export default function Usuarios() {
  return (
    <CrudPage
      titulo="Usuarios"
      endpoint="/usuarios"
      campos={[
        { nombre: "nombres", etiqueta: "Nombres", requerido: true },
        { nombre: "apellidos", etiqueta: "Apellidos", requerido: true },
        { nombre: "correo", etiqueta: "Correo electrónico", requerido: true },
        { nombre: "telefono", etiqueta: "Teléfono" },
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
        { nombre: "nombres", etiqueta: "Nombres" },
        { nombre: "apellidos", etiqueta: "Apellidos" },
        { nombre: "correo", etiqueta: "Correo electrónico" },
        { nombre: "telefono", etiqueta: "Teléfono" },
        {
          nombre: "estado",
          etiqueta: "Estado",
          formatear: (valor) => valor ? "Activo" : "Inactivo",
        },
      ]}
    />
  );
}
