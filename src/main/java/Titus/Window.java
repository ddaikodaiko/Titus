package Titus;

import org.lwjgl.Version;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;

import java.sql.SQLOutput;

import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

public class Window {
    private int width, height;
    private String title;
    private static Window window = null;
    private long glfwWindow;
    private Window(){
    this.height = 1920;
    this.width = 1080;
    this.title= "Mario";
   }
    public static Window get(){
    if (Window.window==null){
        Window.window = new Window();
    }
    return Window.window;
    }
    public void run(){
        System.out.println("La versión de LWJGL usada es:" + Version.getVersion());

        init();
        loop();
        //liberamos la memoria
        glfwFreeCallbacks(glfwWindow);
        glfwDestroyWindow(glfwWindow);

        //terminamos con la instancia.
        glfwTerminate();
        glfwSetErrorCallback(null).free();


    }

    public void init (){
        //Callback del error
        GLFWErrorCallback.createPrint(System.err).set();
        if (!glfwInit()){
            throw new IllegalStateException("No se ha podido inicializar!");
        }
        //configuración:
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE,GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE,GLFW_TRUE);
        glfwWindowHint(GLFW_MAXIMIZED,GLFW_TRUE);

        glfwWindow = glfwCreateWindow(this.width,this.height,this.title,NULL,NULL);
        if (glfwWindow == NULL){
            throw new IllegalStateException("Fallo al crear la ventana");
        }
        //contexto de OPENGL
        glfwMakeContextCurrent(glfwWindow);
        //activar VSYNC
        glfwSwapInterval(1);

        //hacer la ventana visible
        glfwShowWindow(glfwWindow);

        //esta linea es crritica para el funcionamiento de LWJGL
        //EL CONTEXTO DE OPENGL O CUALQUIER CONTEXTO MANEJADO DE MANERA EXTERNA
        //Es detectado por LWJGL en el hilo.
        //usa el metodo createCapabilities y deja usar los bindings de openGL
        GL.createCapabilities();



    };
    public void loop(){
        while (!glfwWindowShouldClose(glfwWindow)){
            //Recoger los eventos
            glfwPollEvents();
            glClearColor(1.0f,1.0f,1.0f,1.0f);

            glClear(GL_COLOR_BUFFER_BIT);

            glfwSwapBuffers(glfwWindow);
        }



    };


}
