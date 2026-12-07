// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateAgentDirectoryRequest extends TeaModel {
    /**
     * <p>The request parameters for creating an agent file directory.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CreateAgentDirectoryRequestBody body;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static CreateAgentDirectoryRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentDirectoryRequest self = new CreateAgentDirectoryRequest();
        return TeaModel.build(map, self);
    }

    public CreateAgentDirectoryRequest setBody(CreateAgentDirectoryRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateAgentDirectoryRequestBody getBody() {
        return this.body;
    }

    public CreateAgentDirectoryRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static class CreateAgentDirectoryRequestBody extends TeaModel {
        /**
         * <p>The path of the parent directory in the selected file space. The root directory is /, and subdirectories end with /.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/</p>
         */
        @NameInMap("directory")
        public String directory;

        /**
         * <p>The name of the new subdirectory, excluding the parent directory path.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>archive</p>
         */
        @NameInMap("name")
        public String name;

        public static CreateAgentDirectoryRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentDirectoryRequestBody self = new CreateAgentDirectoryRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateAgentDirectoryRequestBody setDirectory(String directory) {
            this.directory = directory;
            return this;
        }
        public String getDirectory() {
            return this.directory;
        }

        public CreateAgentDirectoryRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
