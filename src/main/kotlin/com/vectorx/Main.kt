package com.vectorx

import org.lwjgl.glfw.GLFW.*
import org.lwjgl.opengl.GL
import org.lwjgl.opengl.GL11.*
import org.lwjgl.system.MemoryUtil.NULL

fun main() {
    if (!glfwInit()) {
        System.err.println("Unable to initialize GLFW")
        return
    }

    glfwDefaultWindowHints()
    glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE)
    glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE)

    val width = 1280
    val height = 720

    val window = glfwCreateWindow(width, height, "vector-X", NULL, NULL)
    if (window == NULL) {
        glfwTerminate()
        throw RuntimeException("Failed to create GLFW window")
    }

    glfwSetKeyCallback(window) { _, key, _, action, _ ->
        if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE) {
            glfwSetWindowShouldClose(window, true)
        }
    }

    glfwMakeContextCurrent(window)
    // Enable v-sync
    glfwSwapInterval(1)

    // Create OpenGL capabilities after making context current
    GL.createCapabilities()

    // Show the window
    glfwShowWindow(window)

    try {
        while (!glfwWindowShouldClose(window)) {
            glViewport(0, 0, width, height)
            glClearColor(0.10f, 0.12f, 0.15f, 1.0f)
            glClear(GL_COLOR_BUFFER_BIT or GL_DEPTH_BUFFER_BIT)

            // TODO: render game here

            glfwSwapBuffers(window)
            glfwPollEvents()
        }
    } finally {
        glfwDestroyWindow(window)
        glfwTerminate()
    }
}
