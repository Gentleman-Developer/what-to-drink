package com.example.whattodrink.dependencyinjection

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import com.example.whattodrink.database.Drinkdb
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun injectRoomDB(
        @ApplicationContext context: Context) = Room.databaseBuilder(
        context,
        Drinkdb::class.java,
            "DrinkDB").build()

    @Singleton
    @Provides
    fun injectRoomdao(drinkdb: Drinkdb) = drinkdb.drinkdao()
}