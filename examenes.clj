(comment
  (map
   (fn [alumno]
     (println "Unidad I")
     (println "Materia: Fundamentos de Bases de Datos")
     (println (str "Alumno: " alumno))
     (println "Fecha: 4 de octubre del 2016")
     (println)
     (do
       (println "Teoría (cada pregunta vale 1 punto):")
       (println)
       
       (dorun (map println
                   (take 10 (shuffle ["¿Qué es CSV (Comma Separated Values)?"
                                      "Da un ejemplo de 3 registros en formato CSV (Comma Separated Values)."
                                      "¿Qué es SQL?"
                                      "Menciona un ejemplo de un motor de base de datos."
                                      "¿Qué es una tabla?"
                                      "¿Qué es un campo?"
                                      "¿Qué es el tipo de dato de un campo?"
                                      "¿Qué es un registro o una tupla?"
                                      "¿Qué es una llave primaria?"
                                      "¿Qué es una llave foránea?"
                                      "¿Qué es un diagrama entidad-relación?"
                                      "¿Cuál es la diferencia entre los tipos de datos REAL e INTEGER en SQLite?"
                                      "¿Qué tipo de dato se utiliza en SQLite para almacenar textos?"
                                      "¿Qué es una consulta SQL?"
                                      "Da un ejemplo de una consulta SQL."
                                      "Da dos ejemplos de funciones de agregación en SQL (ejemplo: obtener el promedio de todos los registros de un campo de una tabla). Solamente escribe las funciones; no es necesaria una explicación."
                                      "Menciona dos ejemplos de operadores relacionales en SQL (sirven para comparar dos valores)."
                                      "Menciona los dos operadores lógicos vistos en clase (sirven para tomar en consideración dos o más predicados en una cláusula WHERE)."
                                      "Supón que necesitas ordenar descendentemente una serie de registros en una base de datos SQL. ¿Qué cláusula SQL debes usar?"
                                      "Supón que necesitas agrupar una serie de registros de acuerdo a cierto campo de una tabla en una base de datos SQL. ¿Qué cláusula SQL debes usar?"]))))

       (println)

       (println "Diagramas entidad-relación (cada pregunta vale 3 puntos):")

       (println)

       (println "Nota: No olvides especificar las llaves primarias, foráneas y los tipos de datos.
")

       (dorun (map println (take 1 (shuffle ["Mark Zuckerberg, el co-fundador de Facebook, te ha nombrado como diseñador de la base de datos para un nuevo proyecto revolucionario para la red social: los usuarios pueden adjuntar un audio en un post y que la gente le pueda dar likes o dislikes. Lamentablemente, los posts aún solo pueden tener likes, no dislikes, ya que un estudio reveló que esto podría aumentar la taza de suicidios en adolescentes. Dibuja el diagrama entidad-relación que le propondrías a Zuckerberg para este nuevo proyecto."
                                             "Tim Cook, el CEO de Apple, te ha nombrado como diseñador de la base de datos para un nuevo proyecto revolucionario para el iPhone 8: el teléfono celular ahora puede tener muchos usuarios, cada uno con su propia contraseña. Las fotos, los videos, la música y las aplicaciones son filtradas en el dispositivo de acuerdo a qué usuario esté utilizando el celular. Tim Cook afirma que en toda la historia de la computación, jamás se ha visto algo así y que piensa llamarle a esta funcionalidad \"iMulti-User\" y solo por esta funcionalidad el nuevo iPhone 8 justifica su razonable precio de $1,499 dólares. Dibuja el diagrama entidad-relación que le propondrías a Tim Cook.
"]))))

       (println "Instrucciones SQL (cada pregunta vale 2 puntos):")

       (println)

       (dorun (map println (take 10 (shuffle ["¿Cuáles son los nombres de todas las categorías?"
                                              "¿Cuántos autores hay en la base de datos?"
                                              "¿Cuántos autores se apellidan \"Perez\"?"
                                              "¿Cuál es el promedio de vistas de los posts?"
                                              "Crea una nueva tabla que almacene fotografías que tenga al menos tres campos."
                                              "Crea una nueva tabla que almacene archivos que tenga al menos tres campos."
                                              "Crea una nueva tabla que almacene videos que tenga al menos tres campos."
                                              "Muestra el post que tenga más visitas."
                                              "Muestra el post que tenga menos visitas."
                                              "Muestra los primeros cinco posts que fueron insertados en la base de datos."
                                              "Muestra los últimos cinco posts que fueron insertados en la base de datos."
                                              "¿Cuántos autores hay por cada apellido diferente? (por ejemplo: hay 2 \"Ramirez\", 1 \"Chavez\", etc.)."
                                              "Quieres hacer trampa y aparentar que tu blog tiene un 20% más de visitas en todos los posts de la base de datos. Haz una instrucción SQL que entregue los posts con un 20% más de visitas."
                                              "Panchito quiere loguearse como usuario al blog. Introdujo su correo electrónico, \"xXxHotBoyxXx420@yahoo.com\", y su contraseña, la cual es su nombre y su fecha de nacimiento, \"francisco1995\". Revisa si este usuario y contraseña existen en la base de datos usando una sola instrucción SQL."
                                              "Un agente del FBI te envió un correo diciendo que el usuario con clave primaria 5 es un terrorista. Escribe la instrucción SQL que entregue un reporte de todos los comentarios que ha escrito el usuario 5."
                                              "Los comentarios del usuario 5, en efecto, causan terror, así que la siguiente tarea es descubrir el nombre y el apellido del usuario. Escribe la instrucción SQL que muestre esta información."
                                              "Eres un hacker y acabas de apoderarte de la base de datos del blog. Tu primera tarea es extraer todos los correos electrónicos y contraseñas del blog. Escribe una instrucción SQL que muestre esto."
                                              "Acabas de descubrir que las contraseñas están encriptadas en la base de datos. \"De seguro las encriptaron utilizando MD5\", te dices a ti mismo. Como tienes poder total sobre la base de datos, decides insertar un nuevo usuario con una contraseña encriptada con el algoritmo MD5. La clave del usuario es 12345, el correo electrónico es \"l33t_haxxor@gmail.com\" y la contraseña es \"4c882dcb24bcb1bc225391a602feca7c\". Escribe una instrucción SQL que realice esta operación."]))))))

   ["Alexis Valles García"
    "Erik Ulises Casas Sauz"
    "José Eduardo Delgado López"]))


(comment
  (map
   (fn [alumno]
     (println "Unidad I")
     (println "Materia: Programación Orientada a Objetos")
     (println (str "Alumno: " alumno))
     (println "Fecha: 5 de octubre del 2016")
     (println)
     (println "Responde las siguientes preguntas bajo el contexto de programación orientada a objetos.")
     (println)
     
     (dorun (map println
                 (take 7 (shuffle ["¿Cuál es el concepto de herencia?"
                                   "¿Cuál es el concepto de polimorfismo?"
                                   "¿Cuál es el concepto de encapsulación?"
                                   "¿Cuál es el concepto de abstracción?"
                                   "¿Cuál es el concepto de propiedad?"
                                   "¿Cuál es el concepto de método?"
                                   "¿Cuál es el concepto de objeto?"
                                   "¿Cuál es el concepto de clase?"
                                   "¿Qué es programación orientada a objetos?"
                                   "¿Qué significa que una clase, un método o una propiedad sea privada?"
                                   "¿Qué significa que una clase, un método o una propiedad sea pública?"
                                   "En herencia, ¿qué es una superclase?"
                                   "En herencia, ¿qué es una subclase?"]))))

     (dorun (map println
                 (take 1 (shuffle [
                                   "Qué clases, propiedades, métodos y objetos puedes identificar en el siguiente escenario: un sistema de captura de calificaciones para una escuela."
                                   "Qué clases, propiedades, métodos y objetos puedes identificar en el siguiente escenario: un salón de clases."
                                   ]))))

     (dorun (map println
                 (take 1 (shuffle [
                                   "De acuerdo a las siguientes clases, construye un árbol de herencia: motocicleta, helicóptero, vehículo terrestre, barco, vehículo aéreo, avión, vehículo, vehículo acuático, submarino, carro."

                                   "De acuerdo a las siguientes clases, construye un árbol de herencia: caninos, champiñón, gato, animal, tigre, perro, lobo, felinos, seres vivos, plantas, lince, hierba buena, hongos."
                                   ]))))

     (dorun (map println
                 (take 1 (shuffle [
                                   "De acuerdo a las siguientes clases, menciona 3 métodos que realicen la misma función en cada una de estas figuras, pero que el proceso cambie dependiendo de a qué clase se refiera: MP5, AK-47, G3, AR15, UZI (todas son armas de fuego)."

                                   "De acuerdo a las siguientes clases, menciona 3 métodos que realicen la misma función en cada una de estas figuras, pero que el proceso cambie dependiendo de a qué clase se refiera: gato, perro, ardilla, humano, pájaro, pulpo."
                                   ]))))

     (println)

     (println "De acuerdo al siguiente código de una clase en Java, cuáles métodos y propiedades debes ser públicos y cuáles privados. Argumenta tu respuesta.")

     (println)

     (println "// La siguiente clase de Java representa un reloj que simplemente guarda
// el tiempo en el que fue creado. Alguien puede revisar el tiempo solamente 3 veces
// antes de que explote (o sea, si lo revisan una cuarta vez, explota).
// No hay forma de saber cuántos intentos quedan.

public class RelojBomba {
    // Se almacena el tiempo en segundos transcurridos desde
    // el 1ro de enero de 1970 (a esto se le llama Unix Time).
    _____ long timestamp;
    _____ int intentos;

    // A ésto se le llama \"constructor\". Aún no lo vemos en clase,
    // pero simplemente es un proceso que se ejecuta siempre que se
    // crea un nuevo objeto de la clase.
    public RelojBomba() {
        //Obtenemos el UnixTime y se lo asignamos a la propiedad timestamp.
        //Se pone que los intentos sean 3.
    }

    _____ explotar() {
        // Boom
    }
    
    _____ revisarTiempo12H() {
        // Devuelve el tiempo en formato de 12 horas. Por ejemplo: 5:04 PM.
        // Primero revisa si el número de intentos permitidos se alcanzó.
        // Si se acabaron los intentos, se manda llamar el método explotar().
        // Si no se acabaron los intentos, simplemente muestra la hora.
    }

    _____ revisarTiempo24H() {
        // Lo mismo que revisarTiempo12H(), pero formato de 24 horas. Por ejemplo: 17:04
    }
}
")

     (println "Completa las siguientes instrucciones de Clojure para que el resultado sea verdadero.")
     (println)
     
     (dorun (map println (take 20 (shuffle [
                                            "(= (list __) '(:a :b :c))"
                                            "(= #{1 2 3 4} (conj #{1 4 3} __))"
                                            "(= {:a 1, :b 2, :c 3} (conj {:a 1} __ [:c 3]))"
                                            "(= __ (set '(:a :a :b :c :c :c :c :d :d)))"
                                            "(= __ (first '(3 2 1)))"
                                            "(= __ (second [2 3 4]))"
                                            "(= __ (last (list 1 2 3)))"
                                            "(= __ (rest [10 20 30 40]))"
                                            "(= __ ((fn add-five [x] (+ x 5)) 3))"
                                            "(= __ ((fn [x] (+ x 5)) 3))"
                                            "(= __ (#(+ % 5) 3))"
                                            "(= (__ \"Juan\") \"Hola, Juan!\")"
                                            "(= __ (map #(+ % 5) '(1 2 3)))"
                                            "(= __ (filter #(> % 5) '(3 4 5 6 7)))"
                                            "(= 15 (reduce __ [1 2 3 4 5]))"
                                            "(= __ (if-not false 1 0))"
                                            "(= __ (if true 1 0))"                                              ]))))

     (rand-int 8)

     (println)
     
     (println "Responde a las preguntas de acuerdo al siguiente programa hecho en Clojure.")

     (println)

     (println "1  (defn new-class [class-name]
2    (fn [command & args]
3      (case command
4        :name (name class-name))))
5
6  (defmacro defclass [class-name]
7    `(def ~class-name (new-class '~class-name)))
8  
9  (defn new-object [klass]
10   (fn [command & args]
11     (case command
12       :class klass
13       :class-name (klass :name)))
14
15 (def cindy (new-object Person))")

     (println)
     
     (dorun (map println (take 4 (shuffle [
                                           "¿Qué está ocurriendo en la línea 1?"
                                           "¿Qué se está definiendo en la línea 2?"
                                           "En otros lenguajes de programación, ¿cómo se le conoce a la instrucción de la línea 3?"
                                           "Si le damos como argumento :class al case de la línea 11, ¿qué código se ejecutaría?"
                                           "¿Qué se está definiendo en la línea 15?"
                                           "¿Cómo se le conoce a lo que se está definiendo en la línea 6?"
                                           ]))))
     (println))
   
   ["Gutiérrez García Jorge Eduardo"
    "Martín Federico Pacheco Jiménez"]))

(comment
  (map
   (fn [alumno]
     (println "Unidad II")
     (println "Materia: Programación Orientada a Objetos")
     (println (str "Alumno: " alumno))
     (println "Fecha: 16 de noviembre del 2016")
     (println)
     (println "Responde las siguientes preguntas bajo el contexto de programación orientada a objetos.")
     (println)

     
     (dorun (map println
                 (take 8 (shuffle ["¿Qué es una clase abstracta?"
                                   "¿Qué es una interface?"
                                   "¿Qué es un método abstracto?"
                                   "¿Qué funcionalidad tiene la palabra clave \"this\" en algunos lenguajes orientados a objetos como C# o Java?"
                                   "¿Qué es multi-herencia?"
                                   "¿Qué significa que una clase está implementando una interface?"
                                   "Si un programador llega a ti y te dice: 'Ayer tuve problemas con mi programa. Estaba intentando hacer objetos de la clase Figura, pero me salía un error... algo de abstract no sé qué'. Después de reírte de él, ¿cuál le dirías que es el problema?"
                                   "Una persona está coqueteándole a tu pareja diciéndole cosas de programación. De pronto, él le dice '...como todo el mundo sabe, las clases son instancias de objetos, así que debemos tomar un objeto abstracto y usarlo para generar una interface'. ¿Qué le dirías para dejarlo en ridículo?"
                                   "¿Qué beneficios prácticos trae el utilizar clases abstractas e interfaces?"
                                   "¿Qué es un constructor?"
                                   "¿Cuál es el concepto de propiedad?"
                                   "¿Cuál es el concepto de método?"
                                   "¿Cuál es el concepto de objeto?"
                                   "¿Cuál es el concepto de clase?"
                                   "¿Qué significa que una clase, un método o una propiedad sea privada?"
                                   "¿Qué significa que una clase, un método o una propiedad sea pública?"
                                   ]))))

     (println)
     
     (println "¿Qué deduces que está definiendo el siguiente pedazo de código?")

     (println "
public _______ OperateCar {
   int turn(Direction direction,
            double radius,
            double startSpeed,
            double endSpeed);
   int changeLanes(Direction direction,
                   double startSpeed,
                   double endSpeed);
}
")

              (println "¿Qué deduces que está definiendo el siguiente pedazo de código?")
              
              (println "
_______ class Shape{  
  ________ void draw();  
}
")

     (println "De acuerdo al siguiente código en Clojure y tomando en consideración que se ha cargado la librería del sistema de programación orientada a objetos desarrollado en clase, responde a las preguntas de abajo.")

     (println "
(def ardilla (new+ <Animal> \"Alvin\" 5))
(def chango (new+ <Animal> \"Harambe\" 7))
(def plantita (new+ <Planta> \"Hierbabuena\" 7))

(chango :comer ardilla)
")
     
     (dorun (map println
                 (take 5 (shuffle [
                                   "¿Qué es \"def\"?"
                                   "¿Qué son \"ardilla\", \"chango\" y \"plantita\"?"
                                   "¿Cuál es el resultado de la expresión \"(new+ <Animal> \"Alvin\" 5)\"?"
                                   "¿Qué son \"<Animal>\" y \"<Planta>\"?"
                                   "¿Qué es \"new+\" y cuál es su propósito?"
                                   "¿Qué hace la expresión \"(chango :comer ardilla)\"? y, específicamente, qué representa \"chango\", \":comer\" y \"ardilla\"?"
                                   "Asumiendo que la clase <Animal> sólo tiene un constructor y que el código de arriba es correcto, qué error ocurriría si intentamos evaluar la expresión \"(new+ <Animal>)\" (i.e., la función new+ se está llamando con sólo un argumento)."
                                   ]))))

     (println)
     (println "De acuerdo al siguiente código en Clojure y tomando en consideración que se ha cargado la librería del sistema de programación orientada a objetos desarrollado en clase, responde a las preguntas de abajo.")

     (println "
(defclass <SerVivo> <Obj>
  {:nombre \"\"
   :edad 0
   :hambre 0}
  {:init (fn [this nombre edad]
           (this :set :nombre nombre)
           (this :set :edad edad))
   :comer (fn [this obj]
            (println (str \"Me como al \"
                          (obj :type)
                          \" que tiene \"
                          (obj :edad)
                          \" años\")))})")

     (println)

     (dorun (map println
                 (take 5 (shuffle [
"¿Qué es \"<Obj>\"?"
"¿Qué es \"<SerVivo>\"?"
"¿Qué representan \":nombre\", \":edad\" y \":hambre\"?"
"¿Qué representan \":init\" y \":comer\"?"
"¿Qué funcionalidad aporta \":init\" al momento de instanciar la clase \"<SerVivo>\"?"
"¿Qué representa el vector \"[this nombre edad]\" dentro de la función anónima asociada a :init?"
"¿Qué es \"defclass\" y para qué sirve?"
"¿Qué está ocurriendo en la expresión \"(this :set :nombre nombre)\"?"
"¿Cuál sería el resultado de evaluar la expresión \"(this :nombre)\"?"
"Si definiéramos otro método en esta clase con la forma \":método (fn [])\", ¿cómo se le llamaría a este tipo de método?"
                                   ]))))

     (println)
     )
   
   [

    "Osvaldo David Gómez Robledo"
    "Carlos Armando Alcántar González"
    "Gutiérrez García Jorge Eduardo"
    "Alan Fonseca Rosales"
    "Brian Yamil Cobian Mendoza"
    "Martín Federico Pacheco Jiménez"

    ]))

(comment
  (map
   (fn [alumno]
     (println "Unidad II")
     (println "Materia: Fundamentos de Bases de Datos")
     (println (str "Alumno: " alumno))
     (println "Fecha: 17 de noviembre del 2016")
     (println)
     (println "Responde las siguientes preguntas.")
     (println)

     
     (dorun (map println
                 (take 10 (shuffle [
"¿Cuándo se crea una tabla join o tabla intermedia?"
"¿Para qué sirve la normalización?"
"¿Qué es una clave compuesta?"
"¿Qué es un campo no-llave?"
"¿Qué significa que una tabla esté en forma no-normalizada?"
"¿Cuáles formas normales vimos en clase?"
"¿Qué significa que un campo debe contener solo información atómica?"
"Menciona algunas condiciones que se necesitan para que una tabla esté en 1FN."
"Menciona algunas condiciones que se necesitan para que una tabla esté en 2FN."
"Menciona algunas condiciones que se necesitan para que una tabla esté en 3FN."
"¿Qué es una consulta anidada?"
                                   ]))))

     (println)
     
     (println "Abajo se presentan DOS (2 = 1 + 1) tablas no-normalizadas. Normalízalas hasta 3FN.")

     (clojure.pprint/print-table [{:CodLibro 1001 :Titulo "Variables Complejas"
                                            :Autor "Murray Spiegel" :Editorial "McGraw Hill"
                                            :Lector "Pérez Gómez, Juan" :FechaPresta "29/02/1985"
                                            :FechaDev "30/02/1985"}
                                           {:CodLibro 1004 :Titulo "Windows 3.1"
                                            :Autor "E. Petroustsos" :Editorial "Anaya"
                                            :Lector "Ríos Gutiérrez, Ramiro" :FechaPresta "01/01/2017"
                                            :FechaDev "02/01/2017"}
                                           {:CodLibro 1015 :Titulo "Fuentes y Jardínes"
                                            :Autor "Murray Spiegel" :Editorial "McGraw Hill"
                                            :Lector "Roca, René" :FechaPresta "12/07/2015"
                                            :FechaDev "12/08/2015"}
                                           {:CodLibro 1022 :Titulo "Matemáticas Ambientales"
                                            :Autor "Nancy Ramalho" :Editorial "Oracle Corp."
                                            :Lector "García Roque, Luis" :FechaPresta "22/04/2015"
                                            :FechaDev "25/04/2015"}])

     (println)
     (println)
     (println)
     (println)

     (clojure.pprint/print-table [{:CodPelicula 10305 :NomPelicula "El Gato"
                                            :Director "Alejandro Santos" :Productora "Sony"
                                            :NomCliente "Hernandez, Andrea" :FechaDev "16/09/2012"}
                                           {:CodPelicula 12113 :NomPelicula "El Perro"
                                            :Director "Juan Pérez" :Productora "Warner Brothers"
                                            :NomCliente "Mancilla, Alejandra" :FechaDev "06/03/2016"}
                                           {:CodPelicula 54323 :NomPelicula "La Silla"
                                            :Director "Andrea Bravo" :Productora "Fox"
                                            :NomCliente "Hinojosa, Juan" :FechaDev "25/01/2014"}
                                           {:CodPelicula 48661 :NomPelicula "La Mesa"
                                            :Director "Alex Mantilla" :Productora "Sony"
                                            :NomCliente "Tierrita, Ricardo" :FechaDev "11/09/2001"}])

              (println "
De acuerdo al siguiente enunciado, crea una tabla en forma no-normalizada y después normalízala a 3FN.")
              
              (println "
Una empresa necesita una base de datos para sus campañas publicitarias en la web. Sus clientes tienen un nombre, una  dirección, un número de teléfono y una dirección de correo electrónico. Cada cliente puede contratar varios anuncios. Los anuncios quedan identificados por un código y se caracterizan por un nombre, tipo (banner, popup, etc.), título, contenido, categoría (tipo del producto que anuncia) y precio. Hay que tener en cuenta que los anuncios pueden aparecer en más de una página web. A su vez, cada web viene caracterizada por su URL, nombre y tópico de interés y, puede mostrar varios anuncios. Es necesario almacenar la fecha de fin de aparición del anuncio.
")

     (println)
     )
   
   [
    "Paul Alberto Gaspar Campos"
    "Oscar Samuel Castañeda González"
    "Daniel Eduardo Orozco Cárdenas"
    "Alexis Valles García"
    "Erik Ulises Casas Sauz"
    "Daniel López Gaviño"
    "Dulce Margarita Fogle Valadez"
    "Moises David Parra Puente"
    "Alan Fonseca Rosales"
    "Ezequiel Landa Alvarez"
    "Martín Federico Pacheco Jiménez"
    "Cobian Mendoza Brian Yamil"
    "Maldonado Soto Josué Iván"
    "José Eduardo Delgado López"
    "Marco Ulises Coronado Michel"
    "Jesús Israel Badajoz Ramírez"
    "Zatarain Guzmán César Omar"
    ]))


