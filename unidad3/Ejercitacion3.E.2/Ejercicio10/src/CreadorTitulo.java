public abstract class CreadorTitulo {
    protected abstract String jurisdiccion();
    public final Titulo crear(Solicitud solicitud) {
        if (solicitud == null) throw new IllegalArgumentException("Solicitud vacía");
        solicitud.validar();
        String codigo = FirmaDigital.codigo();
        String contenido = "<documento jurisdiccion=\"" + jurisdiccion() + "\"><titular>" + escapar(solicitud.getPropietario()) + "</titular><identificacion>" + escapar(solicitud.getIdentificacion()) + "</identificacion><dato>" + escapar(String.valueOf(solicitud.getInmueble())) + "</dato><codigo>" + codigo + "</codigo></documento>";
        return new Titulo(contenido, codigo, FirmaDigital.firmar(contenido));
    }
    private String escapar(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;");
    }
}
