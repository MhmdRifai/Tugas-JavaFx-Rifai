package Model;

/**
 *
 * @author AERO
 */
public class Sensor {
    private String idSensor;
    private String namaSensor;
    private String nilai;
    private String satuan;

    public Sensor(String idSensor, String namaSensor, String nilai, String satuan) {
        this.idSensor = idSensor;
        this.namaSensor = namaSensor;
        this.nilai = nilai;
        this.satuan = satuan;
    }

    public String getIdSensor() {
        return idSensor;
    }

    public void setIdSensor(String idSensor) {
        this.idSensor = idSensor;
    }

    public String getNamaSensor() {
        return namaSensor;
    }

    public void setNamaSensor(String namaSensor) {
        this.namaSensor = namaSensor;
    }

    public String getNilai() {
        return nilai;
    }

    public void setNilai(String nilai) {
        this.nilai = nilai;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }
}
