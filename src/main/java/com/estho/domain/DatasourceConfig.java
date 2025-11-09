package com.estho.domain;

import io.quarkus.runtime.annotations.StaticInitSafe;
import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithName;

@StaticInitSafe
@ConfigMapping(prefix = "datasource")
public interface DatasourceConfig {

    @WithName("db-kind")
    String dbKind();

    @WithName("db-name")
    String databaseName();

    String username(); 

    String password(); 

    String url();

}