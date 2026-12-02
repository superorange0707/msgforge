package io.msgforge;

import tools.jackson.databind.json.JsonMapper;

/** The JSON settings the application runs with (spring.jackson.use-jackson2-defaults), for tests that build their parts by hand. */
final class TestJson {

    static final JsonMapper MAPPER = JsonMapper.builderWithJackson2Defaults().build();

    private TestJson() {
    }
}
