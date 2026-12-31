// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateKgWorkspaceRequest extends TeaModel {
    /**
     * <p>The request to create a knowledge graph workspace.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("CreateCommand")
    public CreateKgWorkspaceRequestCreateCommand createCommand;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The operator user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    public static CreateKgWorkspaceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateKgWorkspaceRequest self = new CreateKgWorkspaceRequest();
        return TeaModel.build(map, self);
    }

    public CreateKgWorkspaceRequest setCreateCommand(CreateKgWorkspaceRequestCreateCommand createCommand) {
        this.createCommand = createCommand;
        return this;
    }
    public CreateKgWorkspaceRequestCreateCommand getCreateCommand() {
        return this.createCommand;
    }

    public CreateKgWorkspaceRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateKgWorkspaceRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public static class CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm extends TeaModel {
        /**
         * <p>The vector dimensions of the embedding model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Dimensions")
        public Integer dimensions;

        /**
         * <p>The ID of the model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2001</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The ID of the provider.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        @NameInMap("ProviderId")
        public Long providerId;

        public static CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm build(java.util.Map<String, ?> map) throws Exception {
            CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm self = new CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm();
            return TeaModel.build(map, self);
        }

        public CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm setDimensions(Integer dimensions) {
            this.dimensions = dimensions;
            return this;
        }
        public Integer getDimensions() {
            return this.dimensions;
        }

        public CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm setProviderId(Long providerId) {
            this.providerId = providerId;
            return this;
        }
        public Long getProviderId() {
            return this.providerId;
        }

    }

    public static class CreateKgWorkspaceRequestCreateCommand extends TeaModel {
        /**
         * <p>The database name of the referenced graph engine data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>neo4j</p>
         */
        @NameInMap("DbName")
        public String dbName;

        /**
         * <p>The description of the knowledge graph workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>Enterprise business relationship knowledge graph workspace</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the referenced graph engine data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7011001</p>
         */
        @NameInMap("DsId")
        public String dsId;

        /**
         * <p>The type of the referenced graph engine data source. Valid values: NEO4J and LINDORM.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NEO4J</p>
         */
        @NameInMap("DsType")
        public String dsType;

        /**
         * <p>The name of the knowledge graph workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Enterprise knowledge graph</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The referenced embedding model. If this parameter is not specified, no embedding model is configured for the workspace.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("RefEmbeddingLlm")
        public CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm refEmbeddingLlm;

        public static CreateKgWorkspaceRequestCreateCommand build(java.util.Map<String, ?> map) throws Exception {
            CreateKgWorkspaceRequestCreateCommand self = new CreateKgWorkspaceRequestCreateCommand();
            return TeaModel.build(map, self);
        }

        public CreateKgWorkspaceRequestCreateCommand setDbName(String dbName) {
            this.dbName = dbName;
            return this;
        }
        public String getDbName() {
            return this.dbName;
        }

        public CreateKgWorkspaceRequestCreateCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateKgWorkspaceRequestCreateCommand setDsId(String dsId) {
            this.dsId = dsId;
            return this;
        }
        public String getDsId() {
            return this.dsId;
        }

        public CreateKgWorkspaceRequestCreateCommand setDsType(String dsType) {
            this.dsType = dsType;
            return this;
        }
        public String getDsType() {
            return this.dsType;
        }

        public CreateKgWorkspaceRequestCreateCommand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateKgWorkspaceRequestCreateCommand setRefEmbeddingLlm(CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm refEmbeddingLlm) {
            this.refEmbeddingLlm = refEmbeddingLlm;
            return this;
        }
        public CreateKgWorkspaceRequestCreateCommandRefEmbeddingLlm getRefEmbeddingLlm() {
            return this.refEmbeddingLlm;
        }

    }

}
