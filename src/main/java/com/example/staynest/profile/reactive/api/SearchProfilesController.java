package com.example.staynest.profile.reactive.api;


import com.example.staynest.profile.reactive.api.dto.request.GetUserNamesRequestDto;
import com.example.staynest.profile.reactive.query.get_me.GetMeQuery;
import com.example.staynest.profile.reactive.query.get_me.GetMeQueryHandler;
import com.example.staynest.profile.reactive.query.get_me.UserData;
import com.example.staynest.profile.reactive.query.get_search_results.GetSearchResultsQueryHandler;
import com.example.staynest.profile.reactive.query.get_search_results.SearchResultsQuery;
import com.example.staynest.profile.reactive.query.get_user_names.GetUserNamesQuery;
import com.example.staynest.profile.reactive.query.get_user_names.GetUserNamesQueryHandler;
import com.example.staynest.profile.reactive.query.get_user_names.UserNamesData;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/v1/profile/search")
public class SearchProfilesController {

    private final GetSearchResultsQueryHandler getSearchResultsQuery;
    private final GetUserNamesQueryHandler getUserNamesQuery;
    private final GetMeQueryHandler getMeQuery;

    public SearchProfilesController(
            GetSearchResultsQueryHandler getSearchResultsQuery,
            GetUserNamesQueryHandler getUserNamesQuery,
            GetMeQueryHandler getMeQuery
    ){
        this.getSearchResultsQuery = getSearchResultsQuery;
        this.getUserNamesQuery = getUserNamesQuery;
        this.getMeQuery = getMeQuery;
    }

    @GetMapping("/user")
    public Flux<SearchResultsQuery> searchUser(
            @RequestParam("q") String text
    ) {
        if (text.isBlank()) {
            return Flux.empty();
        }

        return this.getSearchResultsQuery.get(text);
    }

    @PostMapping("/names")
    public Flux<UserNamesData> searchNames(
            @Valid @RequestBody GetUserNamesRequestDto dto
            ) {

        return this.getUserNamesQuery.get(
                new GetUserNamesQuery(
                        dto.getUserIds()
                )
        );
    }

    @GetMapping("/me")
    public Mono<UserData> searchUser(
            Authentication authentication
    ) {
        String publicId = (String) authentication.getPrincipal();

        return this.getMeQuery.get(
                new GetMeQuery(
                        publicId
                )
        );
    }

}
