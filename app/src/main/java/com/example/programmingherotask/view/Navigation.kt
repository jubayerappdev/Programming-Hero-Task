package com.example.programmingherotask.view

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "course_list") {
        composable("course_list") {
            CourseListScreen(
                onCourseClick = { courseId ->
                    navController.navigate("course_detail/$courseId")
                }
            )
        }

        composable(
            route = "course_detail/{courseId}",
            arguments = listOf(navArgument("courseId") { type = NavType.StringType })
        ) {
            CourseDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
