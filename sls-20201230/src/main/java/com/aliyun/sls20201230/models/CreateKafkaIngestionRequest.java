// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateKafkaIngestionRequest extends TeaModel {
    /**
     * <p>The detailed configuration of the Kafka import task.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("configuration")
    public KafkaIngestionConfiguration configuration;

    /**
     * <p>The description of the Kafka import task.</p>
     * 
     * <strong>example:</strong>
     * <p>description</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>displayname</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The name of the Kafka import task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ingest-kafka-123455</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The scheduling structure.</p>
     */
    @NameInMap("schedule")
    public Schedule schedule;

    public static CreateKafkaIngestionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateKafkaIngestionRequest self = new CreateKafkaIngestionRequest();
        return TeaModel.build(map, self);
    }

    public CreateKafkaIngestionRequest setConfiguration(KafkaIngestionConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }
    public KafkaIngestionConfiguration getConfiguration() {
        return this.configuration;
    }

    public CreateKafkaIngestionRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateKafkaIngestionRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateKafkaIngestionRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateKafkaIngestionRequest setSchedule(Schedule schedule) {
        this.schedule = schedule;
        return this;
    }
    public Schedule getSchedule() {
        return this.schedule;
    }

}
