package com.example.myreciclerview

//Classe que ens servirà per definir tots els objectes SuperHero i que ens retornarà el llistat dins la variable superHeroList
class JojoProvider {
    companion object{
        val jojoLists = listOf<Jojo>(
            Jojo("Jojo", "Lucky Land Communications", "Jonathan Joestar", "https://upload.wikimedia.org/wikipedia/en/3/34/JonatahanJoestarAraki.png"),
            Jojo("Jojo", "Lucky Land Communications", "Joseph Joestar", "https://static.jojowiki.com/images/thumb/e/e2/latest/20221006235618/Joseph_Joestar_Infobox_Manga.png/800px-Joseph_Joestar_Infobox_Manga.png"),
            Jojo("Jojo", "Lucky Land Communications", "Jotaro Kujo", "https://static.wikia.nocookie.net/jojo/images/5/58/Jotarokujo.png/revision/latest?cb=20170302000742&path-prefix=es"),
            Jojo("Jojo", "Lucky Land Communications", "Josuke Higashikata", "https://static.jojowiki.com/images/thumb/a/a1/latest/20221007024100/Josuke_DU_Infobox_Manga.png/1200px-Josuke_DU_Infobox_Manga.png"),
            Jojo("Jojo", "Lucky Land Communications", "Giorno Giovanna", "https://static.jojowiki.com/images/thumb/2/21/latest/20210313222135/Giorno_Giovanna_Infobox_Manga.png/800px-Giorno_Giovanna_Infobox_Manga.png"))
    }
}