// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateAgentFileUploadRequest extends TeaModel {
    /**
     * <p>The request parameters for initiating an agent file upload.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CreateAgentFileUploadRequestBody body;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If provided, the file space of the specified endpoint is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static CreateAgentFileUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentFileUploadRequest self = new CreateAgentFileUploadRequest();
        return TeaModel.build(map, self);
    }

    public CreateAgentFileUploadRequest setBody(CreateAgentFileUploadRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateAgentFileUploadRequestBody getBody() {
        return this.body;
    }

    public CreateAgentFileUploadRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static class CreateAgentFileUploadRequestBodyFiles extends TeaModel {
        /**
         * <p>The unique identifier assigned to the file by the caller in this upload batch. This ID is used to match the returned upload session.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f1</p>
         */
        @NameInMap("clientFileId")
        public String clientFileId;

        /**
         * <p>The name of the file to upload.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>notes.txt</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The size of the file in bytes. A single file can be 0 to 5,000,000,000 bytes.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("sizeBytes")
        public Long sizeBytes;

        public static CreateAgentFileUploadRequestBodyFiles build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileUploadRequestBodyFiles self = new CreateAgentFileUploadRequestBodyFiles();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileUploadRequestBodyFiles setClientFileId(String clientFileId) {
            this.clientFileId = clientFileId;
            return this;
        }
        public String getClientFileId() {
            return this.clientFileId;
        }

        public CreateAgentFileUploadRequestBodyFiles setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateAgentFileUploadRequestBodyFiles setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class CreateAgentFileUploadRequestBody extends TeaModel {
        /**
         * <p>The path of the parent directory in the selected file space. The root directory is /, and subdirectories must end with /.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/</p>
         */
        @NameInMap("directory")
        public String directory;

        /**
         * <p>The list of files to upload. Specify one item for a single file or multiple items for batch upload.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("files")
        public java.util.List<CreateAgentFileUploadRequestBodyFiles> files;

        public static CreateAgentFileUploadRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileUploadRequestBody self = new CreateAgentFileUploadRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileUploadRequestBody setDirectory(String directory) {
            this.directory = directory;
            return this;
        }
        public String getDirectory() {
            return this.directory;
        }

        public CreateAgentFileUploadRequestBody setFiles(java.util.List<CreateAgentFileUploadRequestBodyFiles> files) {
            this.files = files;
            return this;
        }
        public java.util.List<CreateAgentFileUploadRequestBodyFiles> getFiles() {
            return this.files;
        }

    }

}
