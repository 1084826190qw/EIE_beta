package com.goldemtime.app.data.supabase

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseClient @Inject constructor() {
    
    val client = createSupabaseClient(
        supabaseUrl = "https://bqekqibcwburxlrmhudo.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJxZWtxaWJjd2J1cnhscm1odWRvIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTkxMTIyODksImV4cCI6MjA3NDY4ODI4OX0.CxvwJG2FVkX8APCn-mCWezRI7bUKSvFrhBASY8NdPBs"
    ) {
        install(Postgrest)
        install(Auth)
        install(Realtime)
        install(Storage)
    }
}
