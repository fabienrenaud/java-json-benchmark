package com.github.fabienrenaud.jjb;

import com.cedarsoftware.io.WriteOptionsBuilder;
import com.github.fabienrenaud.jjb.model.Clients;
import com.github.fabienrenaud.jjb.model.Users;
import com.github.fabienrenaud.jjb.support.Api;
import com.github.fabienrenaud.jjb.support.BenchSupport;
import com.github.fabienrenaud.jjb.support.Library;
import org.junit.Test;
import tools.jackson.core.JacksonException;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.fail;

public abstract class JsonBenchmark<T> {

    public final JsonBench BENCH;
    public final BenchSupport BENCH_SUPPORT;
    public final Api BENCH_API;

    public JsonBenchmark(JsonBench BENCH, BenchSupport BENCH_SUPPORT, Api BENCH_API) {
        this.BENCH = BENCH;
        this.BENCH_SUPPORT = BENCH_SUPPORT;
        this.BENCH_API = BENCH_API;
    }

    private static final int ITERATIONS = 3;

    protected void test(Library lib, Object o) {
        if (o == null) { // means it shouldn't be supported.
            assertFalse("Library '" + lib + "' for api '" + BENCH_API + " returned null", supports(lib));
            return;
        }

        if (o instanceof Users || o instanceof Clients) {
            testPojo((T) o);
        } else if (o instanceof com.cedarsoftware.io.JsonObject) {
            String v = com.cedarsoftware.io.JsonIo.toJson(o, new WriteOptionsBuilder().standardJson().build());
            testString(v);
        } else if (o instanceof com.grack.nanojson.JsonObject) {
            String v = com.grack.nanojson.JsonWriter.string(o);
            testString(v);
        } else {
            testString(o.toString());
        }
    }

    private void testString(String v) {
        try {
            testPojo(BENCH.JSON_SOURCE().provider().jackson().readValue(v, pojoType()));
        } catch (JacksonException ex) {
            fail(ex.getMessage());
        }
    }

    private boolean supports(Library lib) {
        return BENCH_SUPPORT.libapis().stream()
            .anyMatch((l) -> l.lib() == lib && l.active() && l.api().contains(BENCH_API));
    }

    protected abstract void testPojo(T obj);

    protected abstract Class<T> pojoType();

    @Test
    public void gson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.GSON, BENCH.gson());
        }
    }

    @Test
    public void jackson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JACKSON, BENCH.jackson());
        }
    }

    @Test
    public void jackson_afterburner() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JACKSON_AFTERBURNER, BENCH.jackson_afterburner());
        }
    }

    @Test
    public void jackson_blackbird() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JACKSON_BLACKBIRD, BENCH.jackson_blackbird());
        }
    }

    @Test
    public void orgjson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.ORGJSON, BENCH.orgjson());
        }
    }

    @Test
    public void genson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.GENSON, BENCH.genson());
        }
    }

    @Test
    public void yasson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.YASSON, BENCH.yasson());
        }
    }

    @Test
    public void jakartajson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JAKARTAJSON, BENCH.jakartajson());
        }
    }

    @Test
    public void flexjson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.FLEXJSON, BENCH.flexjson());
        }
    }

    @Test
    public void fastjson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.FASTJSON, BENCH.fastjson());
        }
    }

    @Test
    public void foryjson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.FORYJSON, BENCH.foryjson());
        }
    }

    @Test
    public void jsonio() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JSONIO, BENCH.jsonio());
        }
    }

    @Test
    public void johnzon() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JOHNZON, BENCH.johnzon());
        }
    }

    @Test
    public void jsonsmart() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JSONSMART, BENCH.jsonsmart());
        }
    }

    @Test
    public void dsljson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.DSLJSON, BENCH.dsljson());
        }
    }

    @Test
    public void dsljson_reflection() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.DSLJSON_REFLECTION, BENCH.dsljson_reflection());
        }
    }

    @Test
    public void avajeJsonb_diesel() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.AVAJEJSONB, BENCH.avajejsonb());
        }
    }

    @Test
    public void avajeJsonb_jackson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.AVAJEJSONB_JACKSON, BENCH.avajejsonb_jackson());
        }
    }

    @Test
    public void logansquare() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.LOGANSQUARE, BENCH.logansquare());
        }
    }

    @Test
    public void jsonsimple() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JSONSIMPLE, BENCH.jsonsimple());
        }
    }

    @Test
    public void nanojson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.NANOJSON, BENCH.nanojson());
        }
    }

    @Test
    public void jodd() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JODD, BENCH.jodd());
        }
    }

    @Test
    public void moshi() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.MOSHI, BENCH.moshi());
        }
    }

    @Test
    public void tapestry() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.TAPESTRY, BENCH.tapestry());
        }
    }

    @Test
    public void minimaljson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.MINIMALJSON, BENCH.minimaljson());
        }
    }

    @Test
    public void mjson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.MJSON, BENCH.mjson());
        }
    }

    @Test
    public void underscore_java() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.UNDERSCORE_JAVA, BENCH.underscore_java());
        }
    }

    @Test
    public void purejson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.PUREJSON, BENCH.purejson());
        }
    }

    @Test
    public void qson() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.QSON, BENCH.qson());
        }
    }

    @Test
    public void antons() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.ANTONS, BENCH.antons());
        }
    }

    @Test
    public void quickbuf_json() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.QUICKBUF_JSON, BENCH.quickbuf_json());
        }
    }

    @Test
    public void wast_json() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.WAST, BENCH.wast());
        }
    }

    @Test
    public void helidon() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.HELIDON, BENCH.helidon());
        }
    }

    @Test
    public void sjf4j_simple() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.SJF4J, BENCH.sjf4j_simple());
        }
    }

    @Test
    public void fastjson_sjf4j() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.FASTJSON_SJF4J, BENCH.fastjson_sjf4j());
        }
    }

    @Test
    public void jackson_sjf4j() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.JACKSON_SJF4J, BENCH.jackson_sjf4j());
        }
    }

    @Test
    public void gson_sjf4j() throws Exception {
        for (int i = 0; i < ITERATIONS; i++) {
            test(Library.GSON_SJF4J, BENCH.gson_sjf4j());
        }
    }

}
