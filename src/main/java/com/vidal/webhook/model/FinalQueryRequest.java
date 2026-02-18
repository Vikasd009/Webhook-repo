package com.vidal.webhook.model;

import java.util.Objects;

public class FinalQueryRequest {

    private String finalQuery;

    public String getFinalQuery() {
        return finalQuery;
    }

    public void setFinalQuery(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    @Override
    public String toString() {
        return "FinalQueryRequest{" +
                "finalQuery='" + finalQuery + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FinalQueryRequest that = (FinalQueryRequest) o;
        return Objects.equals(finalQuery, that.finalQuery);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(finalQuery);
    }
}
