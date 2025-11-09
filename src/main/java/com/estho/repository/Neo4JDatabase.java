package com.estho.repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.QueryConfig;

import com.estho.domain.DatasourceConfig;
import com.estho.domain.Profile;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class Neo4JDatabase implements Database {

    @Inject
    private DatasourceConfig datasourceConfig;

    private Driver driver;

    @PostConstruct
    public void init() {
        // URI examples: "neo4j://localhost", "neo4j+s://xxx.databases.neo4j.io"
        final String dbUri = datasourceConfig.url();
        final String dbUser = datasourceConfig.username();
        final String dbPassword = datasourceConfig.password();

        try {
            this.driver = GraphDatabase.driver(dbUri, AuthTokens.basic(dbUser, dbPassword));
            this.driver.verifyConnectivity();
            System.out.println("Connection established.");

        } catch (Exception e) {
            if(this.driver != null){
                driver.close();
            }

            throw new RuntimeException("Unable to establish connection to Neo4j database.", e);
        }

    }

    @Override
    public Optional<Profile> getProfile(String id) {   
        var result = driver.executableQuery("""
            MATCH (p:Profile)
            WHERE p.id = $id
            RETURN p.id as id, p.name AS name, p.age AS age
            """)
            .withParameters(Map.of("id", id))
            .withConfig(QueryConfig.builder().withDatabase(datasourceConfig.databaseName()).build())
            .execute();

        // Loop through results and do something with them
        var records = result.records();

        // Summary information
        var summary = result.summary();
        System.out.printf("The query %s returned %d records in %d ms.%n",
        summary.query(), records.size(),
        summary.resultAvailableAfter(TimeUnit.MILLISECONDS));

        return records.stream().findFirst().map(r -> r.as(Profile.class)).map(Optional::of).orElse(Optional.empty());
    }

    @Override
    public void addProfile(Profile profile) {
        var result = driver.executableQuery("""
            CREATE (a:Profile {id: $id, name: $name, age: $age})
            """)
            .withParameters(Map.of("id", profile.id(), "name", profile.name(), "age", profile.age()))
            .withConfig(QueryConfig.builder().withDatabase(datasourceConfig.databaseName()).build())
            .execute();

        // Summary information
        var summary = result.summary();
        System.out.printf("Created %d records in %d ms.%n",
        summary.counters().nodesCreated(),
        summary.resultAvailableAfter(TimeUnit.MILLISECONDS));
    }


}
