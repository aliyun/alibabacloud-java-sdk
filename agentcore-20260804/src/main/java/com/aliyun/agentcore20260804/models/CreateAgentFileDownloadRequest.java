// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateAgentFileDownloadRequest extends TeaModel {
    /**
     * <p>The request parameters for requesting the download of agent files.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CreateAgentFileDownloadRequestBody body;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static CreateAgentFileDownloadRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentFileDownloadRequest self = new CreateAgentFileDownloadRequest();
        return TeaModel.build(map, self);
    }

    public CreateAgentFileDownloadRequest setBody(CreateAgentFileDownloadRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateAgentFileDownloadRequestBody getBody() {
        return this.body;
    }

    public CreateAgentFileDownloadRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static class CreateAgentFileDownloadRequestBodyItems extends TeaModel {
        /**
         * <p>The type of the item. FILE indicates a file, and DIRECTORY indicates a directory.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FILE</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>The path of the item in the selected file space. Directory paths must end with a forward slash (/).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/notes.txt</p>
         */
        @NameInMap("path")
        public String path;

        public static CreateAgentFileDownloadRequestBodyItems build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileDownloadRequestBodyItems self = new CreateAgentFileDownloadRequestBodyItems();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileDownloadRequestBodyItems setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public CreateAgentFileDownloadRequestBodyItems setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

    public static class CreateAgentFileDownloadRequestBody extends TeaModel {
        /**
         * <p>The items selected for this operation. At least one item is required. If a directory is selected, all its descendants are included.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("items")
        public java.util.List<CreateAgentFileDownloadRequestBodyItems> items;

        public static CreateAgentFileDownloadRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileDownloadRequestBody self = new CreateAgentFileDownloadRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileDownloadRequestBody setItems(java.util.List<CreateAgentFileDownloadRequestBodyItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<CreateAgentFileDownloadRequestBodyItems> getItems() {
            return this.items;
        }

    }

}
