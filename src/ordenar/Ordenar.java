/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ordenar;

/**
 *
 * @author manuela
 */
public class Ordenar 
{

    private int[] array;
    final private int TAM = 10 ;

    public Ordenar()
    {
        
    }
    //------------------------------------------------------------------------
    /**
    * Constructor de copia 
    * Crea un nuevo objeto Ordenar a partir de otro.
    * @param otra Instancia de Ordenar de la que se copiar�n los datos.
    */
    public Ordenar(Ordenar otra) 
    {            
        this.array = otra.copia();         
    }

    
    //------------------------------------------------------------------------
    /**
     * Crea y devuelve una copia del array interno.
     * @return Un nuevo array de enteros con los mismos valores que el array original.
     */
    public int[] copia()
    {
        int[] nuevoArray = new int[TAM];
        
        for (int i = 0; i < TAM; i++) 
            nuevoArray[i] = this.array[i];
        
        return nuevoArray;
    }
    //------------------------------------------------------------------------
    public void cargar() 
    {
        array = new int[ TAM];
        for( int f = 0; f < TAM; f++) 
            array[f] = (int) (Math.random() * 100);
        

    }

    //------------------------------------------------------------------------
    public void burbuja() 
    {
        for (int i = 0; i < TAM-1; i++) 
        {
            for (int j = TAM-1; j > i; j--) 
            {
                if (array[j] < array[j - 1]) 
                {
                    int aux = array[j];
                    array[j] = array[j - 1];
                    array[j - 1] = aux;
                }
         
            }
            //this.imprimir( "\nIteracion: " +i) ;
        }
          
    }
    //------------------------------------------------------------------------
    public void seleccion() 
    {
        int minimo, aux;
        
        for( int i = 0; i < TAM; i++) 
        {
            minimo = i;
            for( int j = i + 1; j < TAM; j++) 
                if (array[j] < array[minimo]) 
                {
                    minimo = j;
                    aux = array[minimo];
                    array[minimo] = array[i];
                    array[i] = aux;
                }            
        }
    }

    
    //------------------------------------------------------------------------
    public void insercion()
    {
        int aux;       
        int j ;
        
        for( int i = 1; i < TAM; i++)
        {
            aux = array[i];
            for( j = i - 1; j >= 0 && array[j] > aux ; j-- )
            {
                array[ j + 1] = array[ j] ;
                array[ j] = aux ;
            }
        }
    }
    //------------------------------------------------------------------------
    public void imprimir( String _mensaje) 
    {
        System.out.println( _mensaje);
        for (int f = 0; f < array.length; f++) 
            System.out.print(array[f] + " ");   

    }
    

    //------------------------------------------------------------------------
    public static void main(String[] args) 
    {
        
        Ordenar original = new Ordenar();
        original.cargar();
        original.imprimir("\n Vector ORIGINAL sin ordenar: ");
        
        Ordenar copiaBurbuja   = new Ordenar(original);
        Ordenar copiaSeleccion = new Ordenar(original);
        Ordenar copiaInsercion = new Ordenar(original);
        
        copiaBurbuja.burbuja();
        copiaSeleccion.burbuja();
        copiaInsercion.burbuja();
                
        copiaBurbuja.imprimir(   "\n---->>   Vector ordenado por m�todo BURBUJA.");
        copiaSeleccion.imprimir( "\n---->>   Vector ordenado por m�todo SELECCION.");
        copiaInsercion.imprimir( "\n---->>   Vector ordenado por m�todo INSERCION.");
        
        
        System.out.println() ;
    }

}
