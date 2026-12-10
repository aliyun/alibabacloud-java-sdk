// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DeleteAgentFilesRequest extends TeaModel {
    /**
     * <p>The request parameters for deleting an agent file or directory.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public DeleteAgentFilesRequestBody body;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static DeleteAgentFilesRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAgentFilesRequest self = new DeleteAgentFilesRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAgentFilesRequest setBody(DeleteAgentFilesRequestBody body) {
        this.body = body;
        return this;
    }
    public DeleteAgentFilesRequestBody getBody() {
        return this.body;
    }

    public DeleteAgentFilesRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static class DeleteAgentFilesRequestBodyItems extends TeaModel {
        /**
         * <p>The type of the item. Valid values: FILE: indicates a file. DIRECTORY: indicates a directory.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FILE</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>The path of the item in the selected file space. A directory path must end with a forward slash (/).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/notes.txt</p>
         */
        @NameInMap("path")
        public String path;

        public static DeleteAgentFilesRequestBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DeleteAgentFilesRequestBodyItems self = new DeleteAgentFilesRequestBodyItems();
            return TeaModel.build(map, self);
        }

        public DeleteAgentFilesRequestBodyItems setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public DeleteAgentFilesRequestBodyItems setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

    public static class DeleteAgentFilesRequestBody extends TeaModel {
        /**
         * <p>The selected items for this operation. At least one item is required. If a directory is selected, all its descendants are included.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("items")
        public java.util.List<DeleteAgentFilesRequestBodyItems> items;

        public static DeleteAgentFilesRequestBody build(java.util.Map<String, ?> map) throws Exception {
            DeleteAgentFilesRequestBody self = new DeleteAgentFilesRequestBody();
            return TeaModel.build(map, self);
        }

        public DeleteAgentFilesRequestBody setItems(java.util.List<DeleteAgentFilesRequestBodyItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<DeleteAgentFilesRequestBodyItems> getItems() {
            return this.items;
        }

    }

}
