package com.smartcity.explorer.repository;

import com.smartcity.explorer.document.PlaceIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaceSearchRepository extends ElasticsearchRepository<PlaceIndex, String> {

    List<PlaceIndex> findByNameContainingIgnoreCase(String name);
}
