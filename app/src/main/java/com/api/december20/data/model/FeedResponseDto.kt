package com.api.december20.data.model

import com.api.december20.domain.model.FeedResponseModel


data class FeedResponseDto(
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

fun FeedResponseDto.toDomain(): FeedResponseModel {
    return FeedResponseModel(
        info = info?.toDomain(),
        results = results.map { it.toDomain() }
    )
}

fun FeedResponseDto.Info.toDomain(): FeedResponseModel.Info {
    return FeedResponseModel.Info(
        count = count,
        next = next,
        pages = pages,
        prev = prev
    )
}

fun FeedResponseDto.Result.toDomain(): FeedResponseModel.Result {
    return FeedResponseModel.Result(
        created = created,
        episode = episode,
        gender = gender,
        id = id,
        image = image,
        location = location?.toDomain(),
        name = name,
        origin = origin?.toDomain(),
        species = species,
        status = status,
        type = type,
        url = url
    )
}

fun FeedResponseDto.Result.Location.toDomain(): FeedResponseModel.Result.Location {
    return FeedResponseModel.Result.Location(
        name = name,
        url = url
    )
}

fun FeedResponseDto.Result.Origin.toDomain(): FeedResponseModel.Result.Origin {
    return FeedResponseModel.Result.Origin(
        name = name,
        url = url
    )
}