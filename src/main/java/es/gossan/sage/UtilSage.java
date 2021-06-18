package es.gossan.sage;

import org.apache.commons.lang3.StringUtils;

import es.gossan.sage.dto.SClienteDTO;

public enum UtilSage {
    instance;

    private static final int NIF = 1;
    private static final int CIF = 2;
    private static final int PASAPORTE = 3;
    private static final int NIE = 4;
    private static final int DNI = 6;

    public static final String TYPE_CHAR = "Char";
    public static final String TYPE_DATE = "Date";
    public static final String TYPE_INTEGER = "Integer";

    public String getName(SClienteDTO dto, int size) {
        return StringUtils.substring(getName(dto), 0, size);
    }

    public String getName(SClienteDTO dto) {
        StringBuilder name = new StringBuilder();
        if (!StringUtils.isBlank(dto.getApellido1())) {
            name.append(dto.getApellido1().trim());
        }
        if (!StringUtils.isBlank(dto.getApellido2())) {
            name.append((name.length() > 0) ? " " : "").append(dto.getApellido2().trim());
        }

        if (!StringUtils.isBlank(dto.getNombre())) {
            name.append((name.length() > 0) ? " " : "").append(dto.getNombre().trim());
        }
        return name.toString();
    }

    public String getCodDireccion(SClienteDTO dto, String tipo) {
        return "T" + dto.getnContrato() + tipo;
        // return String.valueOf(dto.getCodCliente());
    }

    public String getTipoDocumentoSage(SClienteDTO dto) {
        switch (dto.getTipoIdentificador().intValue()) {
            case NIF:
                return "NI";
            case CIF:
                return "CI";
            case PASAPORTE:
                return "PS";
            case NIE:
                return "NIE";
            case DNI:
                return "DN";
        }
        return "OT";
    }
}
