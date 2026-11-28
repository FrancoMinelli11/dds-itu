public abstract class CreadorComprobante {
    protected abstract String jurisdiccion();
    public final Comprobante crear(Solicitud solicitud) {
        if (solicitud == null) throw new IllegalArgumentException("Solicitud vacía");
        solicitud.validar();
        String codigo = FirmaDigital.codigo();
        String contenido = "<documento jurisdiccion=\"" + jurisdiccion() + "\"><titular>" + escapar(solicitud.getContribuyente()) + "</titular><identificacion>" + escapar(solicitud.getIdentificacionFiscal()) + "</identificacion><dato>" + escapar(String.valueOf(solicitud.getImporte())) + "</dato><codigo>" + codigo + "</codigo></documento>";
        return new Comprobante(contenido, codigo, FirmaDigital.firmar(contenido));
    }
    private String escapar(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;");
    }
}
