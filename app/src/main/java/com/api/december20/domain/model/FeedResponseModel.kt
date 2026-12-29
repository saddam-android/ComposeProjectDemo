package com.api.december20.domain.model


data class FeedResponseModel(
    var info: Info? = Info(),
    var results: List<Result> = emptyList()
) {
    data class Info(
        var count: Int? = 0, // 826
        var next: String? = "", // https://rickandmortyapi.com/api/character?page=2
        var pages: Int? = 0, // 42
        var prev: Any? = Any() // null
    )

    data class Result(
        var created: String? = "", // 2017-11-04T18:48:46.250Z
        var episode: List<String?>? = listOf(),
        var gender: String? = "", // Male
        var id: Int? = 0, // 1
        var image: String? = "", // https://rickandmortyapi.com/api/character/avatar/1.jpeg
        var location: Location? = Location(),
        var name: String? = "", // Rick Sanchez
        var origin: Origin? = Origin(),
        var species: String? = "", // Human
        var status: String? = "", // Alive
        var type: String? = "",
        var url: String? = "" // https://rickandmortyapi.com/api/character/1
    ) {
        data class Location(
            var name: String? = "", // Citadel of Ricks
            var url: String? = "" // https://rickandmortyapi.com/api/location/3
        )

        data class Origin(
            var name: String? = "", // Earth (C-137)
            var url: String? = "" // https://rickandmortyapi.com/api/location/1
        )
    }
}