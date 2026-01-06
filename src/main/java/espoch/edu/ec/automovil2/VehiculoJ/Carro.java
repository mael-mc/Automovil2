
package espoch.edu.ec.automovil2.VehiculoJ;


public class Carro {
       private String marca;
       private int modelo;
       private double motor;
       private TipoCombustible tipoCombustible;
       private TipoAutomovil tipoAutomovil;
       private int numeroPuertas;
       private int cantidadAsientos;
       private double velocidadMaxima;
       private Color color;
       private double velocidadActual;

    // Constructor
    public Carro(String marca, int modelo, double motor, TipoCombustible tipoCombustible, TipoAutomovil tipoAutomovil, int numeroPuertas, int cantidadAsientos, double velocidadMaxima, Color color, double velocidadActual) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.tipoCombustible = tipoCombustible;
        this.tipoAutomovil = tipoAutomovil;
        this.numeroPuertas = numeroPuertas;
        this.cantidadAsientos = cantidadAsientos;
        this.velocidadMaxima = velocidadMaxima;
        this.color = color;
        this.velocidadActual = velocidadActual;
    }

    // Getters y Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getModelo() { return modelo; }
    public void setModelo(int modelo) { this.modelo = modelo; }

    public double getMotor() { return motor; }
    public void setMotor(double motor) { this.motor = motor; }

    public TipoCombustible getTipoCombustible() { return tipoCombustible; }
    public void setTipoCombustible(TipoCombustible tipoCombustible) { this.tipoCombustible = tipoCombustible; }

    public TipoAutomovil getTipoAutomovil() { return tipoAutomovil; }
    public void setTipoAutomovil(TipoAutomovil tipoAutomovil) { this.tipoAutomovil = tipoAutomovil; }

    public int getNumeroPuertas() { return numeroPuertas; }
    public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas; }

    public int getCantidadAsientos() { return cantidadAsientos; }
    public void setCantidadAsientos(int cantidadAsientos) { this.cantidadAsientos = cantidadAsientos; }

    public double getVelocidadMaxima() { return velocidadMaxima; }
    public void setVelocidadMaxima(double velocidadMaxima) { this.velocidadMaxima = velocidadMaxima; }

    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }

    public double getVelocidadActual() { return velocidadActual; }
    public void setVelocidadActual(double velocidadActual) { this.velocidadActual = velocidadActual; }

    // Métodos de control de velocidad
    public void acelerar(double incremento) {
        if (velocidadActual + incremento > velocidadMaxima) {
            System.out.println("No se puede acelerar más allá de la velocidad máxima.");
        } else {
            velocidadActual += incremento;
        }
        System.out.println("Velocidad actual: " + velocidadActual + " km/h");
    }

    public void desacelerar(double decremento) {
        if (velocidadActual - decremento < 0) {
            System.out.println("No se puede desacelerar por debajo de 0.");
        } else {
            velocidadActual -= decremento;
        }
        System.out.println("Velocidad actual: " + velocidadActual + " km/h");
    }

    public void frenar() {
        velocidadActual = 0;
        System.out.println("El automóvil ha frenado. Velocidad actual: " + velocidadActual + " km/h");
    }

    public double calcularTiempoLlegada(double distanciaKm) {
        if (velocidadActual == 0) {
            System.out.println("El vehículo está detenido");
            return -1;
        }
        return distanciaKm / velocidadActual;
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Motor: " + motor + " L");
        System.out.println("Tipo de Combustible: " + tipoCombustible);
        System.out.println("Tipo de Automóvil: " + tipoAutomovil);
        System.out.println("Número de Puertas: " + numeroPuertas);
        System.out.println("Cantidad de Asientos: " + cantidadAsientos);
        System.out.println("Velocidad Máxima: " + velocidadMaxima + " km/h");
        System.out.println("Color: " + color);
        System.out.println("Velocidad Actual: " + velocidadActual + " km/h");
    }
}
