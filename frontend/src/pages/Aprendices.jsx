
import CrudPage from "../components/CrudPage";

export default function Aprendices() {
  return (
    <CrudPage
      titulo="Aprendices"
      endpoint="/aprendices"
      campos={[
        { nombre: "documento", etiqueta: "Documento", requerido: true },
        { nombre: "nombres", etiqueta: "Nombres", requerido: true },
        { nombre: "apellidos", etiqueta: "Apellidos", requerido: true },
        { nombre: "correo", etiqueta: "Correo electrónico", requerido: true },
        { nombre: "telefono", etiqueta: "Teléfono" },
        {
          nombre: "estado",
          etiqueta: "Estado",
          tipo: "select",
          requerido: true,
          valorInicial: "ACTIVO",
          opciones: [
            { valor: "ACTIVO", etiqueta: "Activo" },
            { valor: "INACTIVO", etiqueta: "Inactivo" },
          ],
        },
        { nombre: "fichaId", etiqueta: "ID de la ficha", tipo: "number", requerido: true },
      ]}
      columnas={[
        { nombre: "documento", etiqueta: "Documento" },
        { nombre: "nombres", etiqueta: "Nombres" },
        { nombre: "apellidos", etiqueta: "Apellidos" },
        { nombre: "correo", etiqueta: "Correo" },
        { nombre: "estado", etiqueta: "Estado" },
        { nombre: "fichaId", etiqueta: "Ficha" },
      ]}
    />
  );
}
