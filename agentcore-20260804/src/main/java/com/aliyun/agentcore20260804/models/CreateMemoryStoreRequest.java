// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateMemoryStoreRequest extends TeaModel {
    /**
     * <p>The request to create a memory store.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CreateMemoryStoreRequestBody body;

    /**
     * <p>The client token.</p>
     * 
     * <strong>example:</strong>
     * <p>memory-store-create-20260909-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateMemoryStoreRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMemoryStoreRequest self = new CreateMemoryStoreRequest();
        return TeaModel.build(map, self);
    }

    public CreateMemoryStoreRequest setBody(CreateMemoryStoreRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateMemoryStoreRequestBody getBody() {
        return this.body;
    }

    public CreateMemoryStoreRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class CreateMemoryStoreRequestBodyEncryption extends TeaModel {
        /**
         * <p>The customer key ID.</p>
         * 
         * <strong>example:</strong>
         * <p>key-example</p>
         */
        @NameInMap("keyId")
        public String keyId;

        /**
         * <p>The encryption mode.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        @NameInMap("mode")
        public String mode;

        public static CreateMemoryStoreRequestBodyEncryption build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreRequestBodyEncryption self = new CreateMemoryStoreRequestBodyEncryption();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreRequestBodyEncryption setKeyId(String keyId) {
            this.keyId = keyId;
            return this;
        }
        public String getKeyId() {
            return this.keyId;
        }

        public CreateMemoryStoreRequestBodyEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

    }

    public static class CreateMemoryStoreRequestBodySourceResource extends TeaModel {
        /**
         * <p>Specifies an exact match for the primary agent name. If this parameter is omitted or an empty array is passed, all agents are imported.</p>
         */
        @NameInMap("agentIds")
        public java.util.List<String> agentIds;

        /**
         * <p>Matches any agent name in the trajectory. If this parameter is omitted or an empty array is passed, all agents are matched.</p>
         */
        @NameInMap("agentNames")
        public java.util.List<String> agentNames;

        /**
         * <p>Required when source is specified. Enter the name of the AgentLoop space to which the source belongs. The space must be in the same region as the workspace to which the memory store belongs. The system resolves the trajectory storage location in the background.</p>
         * 
         * <strong>example:</strong>
         * <p>support-demo</p>
         */
        @NameInMap("agentSpace")
        public String agentSpace;

        /**
         * <p>The start time for reading trajectories based on the trajectory reception time, in ISO 8601 format. If this parameter is omitted, the import starts from the creation time of the memory store.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T06:00:00Z</p>
         */
        @NameInMap("beginTime")
        public String beginTime;

        /**
         * <p>A non-negative integer. If this parameter is omitted, no limit is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("minStepCount")
        public Integer minStepCount;

        /**
         * <p>Matches any service name. A trailing asterisk (*) is supported in the name. If this parameter is omitted or an empty array is passed, all services are matched.</p>
         */
        @NameInMap("serviceNames")
        public java.util.List<String> serviceNames;

        public static CreateMemoryStoreRequestBodySourceResource build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreRequestBodySourceResource self = new CreateMemoryStoreRequestBodySourceResource();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreRequestBodySourceResource setAgentIds(java.util.List<String> agentIds) {
            this.agentIds = agentIds;
            return this;
        }
        public java.util.List<String> getAgentIds() {
            return this.agentIds;
        }

        public CreateMemoryStoreRequestBodySourceResource setAgentNames(java.util.List<String> agentNames) {
            this.agentNames = agentNames;
            return this;
        }
        public java.util.List<String> getAgentNames() {
            return this.agentNames;
        }

        public CreateMemoryStoreRequestBodySourceResource setAgentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }
        public String getAgentSpace() {
            return this.agentSpace;
        }

        public CreateMemoryStoreRequestBodySourceResource setBeginTime(String beginTime) {
            this.beginTime = beginTime;
            return this;
        }
        public String getBeginTime() {
            return this.beginTime;
        }

        public CreateMemoryStoreRequestBodySourceResource setMinStepCount(Integer minStepCount) {
            this.minStepCount = minStepCount;
            return this;
        }
        public Integer getMinStepCount() {
            return this.minStepCount;
        }

        public CreateMemoryStoreRequestBodySourceResource setServiceNames(java.util.List<String> serviceNames) {
            this.serviceNames = serviceNames;
            return this;
        }
        public java.util.List<String> getServiceNames() {
            return this.serviceNames;
        }

    }

    public static class CreateMemoryStoreRequestBodySource extends TeaModel {
        /**
         * <p>Required when source is specified. Select an AgentLoop AgentSpace and trajectory filter conditions.</p>
         */
        @NameInMap("resource")
        public CreateMemoryStoreRequestBodySourceResource resource;

        /**
         * <p>Required when source is specified. Set the value to TRAJECTORY, which indicates that AgentLoop trajectories are imported.</p>
         * 
         * <strong>example:</strong>
         * <p>TRAJECTORY</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateMemoryStoreRequestBodySource build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreRequestBodySource self = new CreateMemoryStoreRequestBodySource();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreRequestBodySource setResource(CreateMemoryStoreRequestBodySourceResource resource) {
            this.resource = resource;
            return this;
        }
        public CreateMemoryStoreRequestBodySourceResource getResource() {
            return this.resource;
        }

        public CreateMemoryStoreRequestBodySource setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateMemoryStoreRequestBody extends TeaModel {
        /**
         * <p>The description of the memory store. The description can be up to 1,024 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Used to store long-term user preferences</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The data encryption settings.</p>
         */
        @NameInMap("encryption")
        public CreateMemoryStoreRequestBodyEncryption encryption;

        /**
         * <p>The custom extraction instructions. The instructions can be up to 4,096 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Extract only long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("extractInstructions")
        public String extractInstructions;

        /**
         * <p>The name of the memory store. The name must be 1 to 64 characters in length and can contain only lowercase letters, digits, and hyphens (-). The name cannot be modified after creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-memory</p>
         */
        @NameInMap("memoryStoreName")
        public String memoryStoreName;

        /**
         * <p>Optional. Select an AgentLoop AgentSpace in the same region as the memory store. The system continuously imports trajectories in the background based on the configuration.</p>
         */
        @NameInMap("source")
        public CreateMemoryStoreRequestBodySource source;

        public static CreateMemoryStoreRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreRequestBody self = new CreateMemoryStoreRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateMemoryStoreRequestBody setEncryption(CreateMemoryStoreRequestBodyEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public CreateMemoryStoreRequestBodyEncryption getEncryption() {
            return this.encryption;
        }

        public CreateMemoryStoreRequestBody setExtractInstructions(String extractInstructions) {
            this.extractInstructions = extractInstructions;
            return this;
        }
        public String getExtractInstructions() {
            return this.extractInstructions;
        }

        public CreateMemoryStoreRequestBody setMemoryStoreName(String memoryStoreName) {
            this.memoryStoreName = memoryStoreName;
            return this;
        }
        public String getMemoryStoreName() {
            return this.memoryStoreName;
        }

        public CreateMemoryStoreRequestBody setSource(CreateMemoryStoreRequestBodySource source) {
            this.source = source;
            return this;
        }
        public CreateMemoryStoreRequestBodySource getSource() {
            return this.source;
        }

    }

}
