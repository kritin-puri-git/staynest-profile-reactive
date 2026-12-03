package com.example.staynest.profile.reactive.query.get_user_names;

import java.util.List;

public record GetUserNamesQuery(
        List<String> publicIds
) {
}
