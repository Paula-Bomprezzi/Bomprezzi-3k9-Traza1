import Repositorio.InMemoryRepository;

import java.util.List;
import java.util.Optional;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Creo un repo de empresas
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();


        //Crear un país ( Argentina).

        Pais argentina = Pais.builder() //creo un objeto builder que luegos e copia a Pais
                .nombre("Argentina")
                .build();

        //Crear una provincia relacionarla con el país (Buenos Aires).

        Provincia buenosAires = Provincia.builder()
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();
        //Crear 1 localidad de Buenos Aires, estableciendo su relación ( Caba ).

        Localidad caba = Localidad.builder()
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        //Crear un domicilio para Caba

        Domicilio dom1 = Domicilio.builder()
                .numero(123)
                .cp(321)
                .calle("Main")
                .localidad(caba)
                .build();

        //Crear otra localidad de Buenos Aires, estableciendo su relación ( La Plata ).
        Localidad laPlata = Localidad.builder()
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();

        //Crear un domicilio para La Plata
        Domicilio dom2 = Domicilio.builder()
                .numero(456)
                .cp(1900)
                .calle("Avenida 7")
                .localidad(laPlata)
                .build();

        //Crear otra provincia relacionarla con el país (Córdoba).
        Provincia cordoba = Provincia.builder()
                .nombre("Córdoba")
                .pais(argentina)
                .build();

        //Crear 1 localidad de Córdoba, estableciendo su relación ( Córdoba Capital ).
        Localidad cordobaCapital = Localidad.builder()
                .nombre("Córdoba Capital")
                .provincia(cordoba)
                .build();

        //Crear un domicilio para Córdoba Capital.
        Domicilio dom3 = Domicilio.builder()
                .numero(789)
                .cp(5000)
                .calle("San Martín")
                .localidad(cordobaCapital)
                .build();

        //Crear otra localidad de Córdoba, estableciendo su relación ( Villa Carlos Paz ).
        Localidad villaCarlosPaz = Localidad.builder()
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();

        //Crear un domicilio para Villa Carlos Paz.
        Domicilio dom4 = Domicilio.builder()
                .numero(321)
                .cp(5152)
                .calle("Av. San Martín")
                .localidad(villaCarlosPaz)
                .build();

        //Crear la Sucursal1 y relacionarla con el domicilio de Caba.
        Sucursal sucursal1 = Sucursal.builder()
                .nombre("Sucursal1")
                .horarioApertura(java.time.LocalTime.of(9, 0))
                .horarioCierre(java.time.LocalTime.of(18, 0))
                .es_Casa_Matriz(true)
                .domicilioSucursal(dom1)
                .build();

        //Crear la Sucursal2 y relacionarla con el domicilio de La Plata.
        Sucursal sucursal2 = Sucursal.builder()
                .nombre("Sucursal2")
                .horarioApertura(java.time.LocalTime.of(9, 0))
                .horarioCierre(java.time.LocalTime.of(18, 0))
                .es_Casa_Matriz(false)
                .domicilioSucursal(dom2)
                .build();

        //Crear la Sucursal3 y relacionarla con el domicilio de Córdoba Capital.
        Sucursal sucursal3 = Sucursal.builder()
                .nombre("Sucursal3")
                .horarioApertura(java.time.LocalTime.of(9, 0))
                .horarioCierre(java.time.LocalTime.of(18, 0))
                .es_Casa_Matriz(false)
                .domicilioSucursal(dom3)
                .build();

        //Crear la Sucursal4 y relacionarla con el domicilio de Villa Carlos Paz.
        Sucursal sucursal4 = Sucursal.builder()
                .nombre("Sucursal4")
                .horarioApertura(java.time.LocalTime.of(9, 0))
                .horarioCierre(java.time.LocalTime.of(18, 0))
                .es_Casa_Matriz(false)
                .domicilioSucursal(dom4)
                .build();

        //Crear la Empresa1 y relacionarlas con la sucursal 1 y 2.
        Empresa empresa1 = Empresa.builder()
                .nombre("Empresa1")
                .razonSocial("Empresa 1 S.A.")
                .cuil(20123456789L)
                .logo("logo1.png")
                .build();
        
        empresa1.getSucursales().add(sucursal1);
        empresa1.getSucursales().add(sucursal2);

        //Crear la Empresa2 y relacionarla con la sucursal 3 y 4.
        Empresa empresa2 = Empresa.builder()
                .nombre("Empresa2")
                .razonSocial("Empresa 2 S.A.")
                .cuil(20987654321L)
                .logo("logo2.png")
                .build();
        
        empresa2.getSucursales().add(sucursal3);
        empresa2.getSucursales().add(sucursal4);

        //Agregar las empresas al repositorio
        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        //Mostrar información de las empresas creadas
        System.out.println("Empresas creadas:");
        System.out.println(empresa1);
        System.out.println(empresa2);


        // Mostrar todas las empresas
        System.out.println("Todas las empresas:");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        // Buscar empresa por ID
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa encontrada por ID 1: " + e));

        // Buscar empresa por nombre
        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("Empresas con nombre 'Empresa 1':");
        empresasPorNombre.forEach(System.out::println);

        // Actualizar empresa por ID
        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("Empresa 1 Actualizada")
                .razonSocial("Razon Social 1 Actualizada")
                .cuil(12345678901L)
                .sucursales(empresa1.getSucursales())
                .build();

        empresaRepository.modificacion(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("Empresa después de la actualización: " + e));

        // Eliminar empresa por ID
        empresaRepository.baja(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }



    }
}