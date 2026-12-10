// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BatchDeleteAgentFilesRequest extends TeaModel {
    /**
     * <p>The request parameters for deleting agent files or directories.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public BatchDeleteAgentFilesRequestBody body;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static BatchDeleteAgentFilesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteAgentFilesRequest self = new BatchDeleteAgentFilesRequest();
        return TeaModel.build(map, self);
    }

    public BatchDeleteAgentFilesRequest setBody(BatchDeleteAgentFilesRequestBody body) {
        this.body = body;
        return this;
    }
    public BatchDeleteAgentFilesRequestBody getBody() {
        return this.body;
    }

    public BatchDeleteAgentFilesRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static class BatchDeleteAgentFilesRequestBodyItems extends TeaModel {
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
         * <p>The path of the item in the selected file space. Directory paths end with a forward slash (/).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/notes.txt</p>
         */
        @NameInMap("path")
        public String path;

        public static BatchDeleteAgentFilesRequestBodyItems build(java.util.Map<String, ?> map) throws Exception {
            BatchDeleteAgentFilesRequestBodyItems self = new BatchDeleteAgentFilesRequestBodyItems();
            return TeaModel.build(map, self);
        }

        public BatchDeleteAgentFilesRequestBodyItems setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public BatchDeleteAgentFilesRequestBodyItems setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

    public static class BatchDeleteAgentFilesRequestBody extends TeaModel {
        /**
         * <p>The selected items for this operation. At least one item is required. When a directory is selected, all its descendants are included.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("items")
        public java.util.List<BatchDeleteAgentFilesRequestBodyItems> items;

        public static BatchDeleteAgentFilesRequestBody build(java.util.Map<String, ?> map) throws Exception {
            BatchDeleteAgentFilesRequestBody self = new BatchDeleteAgentFilesRequestBody();
            return TeaModel.build(map, self);
        }

        public BatchDeleteAgentFilesRequestBody setItems(java.util.List<BatchDeleteAgentFilesRequestBodyItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<BatchDeleteAgentFilesRequestBodyItems> getItems() {
            return this.items;
        }

    }

}
