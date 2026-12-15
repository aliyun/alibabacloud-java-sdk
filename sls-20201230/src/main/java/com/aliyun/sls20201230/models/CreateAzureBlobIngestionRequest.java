// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateAzureBlobIngestionRequest extends TeaModel {
    /**
     * <p>The Azure Blob import configuration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("configuration")
    public AzureBlobIngestionConfiguration configuration;

    /**
     * <p>The description of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name of the Azure Blob task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-azure-blob-job</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The name of the Azure Blob import task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ingest-azureblob-111111</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The scheduling type. You do not need to specify this parameter in most cases.</p>
     */
    @NameInMap("schedule")
    public Schedule schedule;

    public static CreateAzureBlobIngestionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAzureBlobIngestionRequest self = new CreateAzureBlobIngestionRequest();
        return TeaModel.build(map, self);
    }

    public CreateAzureBlobIngestionRequest setConfiguration(AzureBlobIngestionConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }
    public AzureBlobIngestionConfiguration getConfiguration() {
        return this.configuration;
    }

    public CreateAzureBlobIngestionRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateAzureBlobIngestionRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateAzureBlobIngestionRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateAzureBlobIngestionRequest setSchedule(Schedule schedule) {
        this.schedule = schedule;
        return this;
    }
    public Schedule getSchedule() {
        return this.schedule;
    }

}
