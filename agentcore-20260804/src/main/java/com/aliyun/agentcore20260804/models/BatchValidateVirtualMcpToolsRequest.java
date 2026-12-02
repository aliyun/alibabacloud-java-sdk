// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BatchValidateVirtualMcpToolsRequest extends TeaModel {
    /**
     * <p>The batch validation request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public BatchValidateVirtualMcpToolsRequestBody body;

    public static BatchValidateVirtualMcpToolsRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchValidateVirtualMcpToolsRequest self = new BatchValidateVirtualMcpToolsRequest();
        return TeaModel.build(map, self);
    }

    public BatchValidateVirtualMcpToolsRequest setBody(BatchValidateVirtualMcpToolsRequestBody body) {
        this.body = body;
        return this;
    }
    public BatchValidateVirtualMcpToolsRequestBody getBody() {
        return this.body;
    }

    public static class BatchValidateVirtualMcpToolsRequestBody extends TeaModel {
        /**
         * <p>The saved virtual MCP IDs in the current workspace. You can specify 1 to 20 unique IDs. The server validates the IDs based on the saved tool selections, revision numbers, and digest baselines. A single batch can involve up to 10 different source MCPs, and up to 10 sources can be checked concurrently in each round.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("mcpIds")
        public java.util.List<String> mcpIds;

        public static BatchValidateVirtualMcpToolsRequestBody build(java.util.Map<String, ?> map) throws Exception {
            BatchValidateVirtualMcpToolsRequestBody self = new BatchValidateVirtualMcpToolsRequestBody();
            return TeaModel.build(map, self);
        }

        public BatchValidateVirtualMcpToolsRequestBody setMcpIds(java.util.List<String> mcpIds) {
            this.mcpIds = mcpIds;
            return this;
        }
        public java.util.List<String> getMcpIds() {
            return this.mcpIds;
        }

    }

}
