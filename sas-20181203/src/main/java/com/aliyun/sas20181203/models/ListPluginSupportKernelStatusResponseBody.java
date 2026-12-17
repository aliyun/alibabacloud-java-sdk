// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListPluginSupportKernelStatusResponseBody extends TeaModel {
    /**
     * <p>The list of information about the kernels supported by the plugin.</p>
     */
    @NameInMap("List")
    public java.util.List<ListPluginSupportKernelStatusResponseBodyList> list;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>F8B6F758-BCD4-597A-8A2C-DA5A552C****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListPluginSupportKernelStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPluginSupportKernelStatusResponseBody self = new ListPluginSupportKernelStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPluginSupportKernelStatusResponseBody setList(java.util.List<ListPluginSupportKernelStatusResponseBodyList> list) {
        this.list = list;
        return this;
    }
    public java.util.List<ListPluginSupportKernelStatusResponseBodyList> getList() {
        return this.list;
    }

    public ListPluginSupportKernelStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListPluginSupportKernelStatusResponseBodyList extends TeaModel {
        /**
         * <p>The name of the plugin type. Valid values:</p>
         * <ul>
         * <li><strong>alihips</strong>: Executes the virus and trojan protection feature.</li>
         * <li><strong>alisecguard</strong>: Executes the attack prevention feature.</li>
         * <li><strong>alinet</strong>: Protects servers against network-side attacks.</li>
         * <li><strong>aliwebguard</strong>: Executes the file tamper-proofing feature.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alihips</p>
         */
        @NameInMap("PluginName")
        public String pluginName;

        /**
         * <p>Indicates whether the plugin is supported. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Supported.</li>
         * <li><strong>false</strong>: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Support")
        public Boolean support;

        public static ListPluginSupportKernelStatusResponseBodyList build(java.util.Map<String, ?> map) throws Exception {
            ListPluginSupportKernelStatusResponseBodyList self = new ListPluginSupportKernelStatusResponseBodyList();
            return TeaModel.build(map, self);
        }

        public ListPluginSupportKernelStatusResponseBodyList setPluginName(String pluginName) {
            this.pluginName = pluginName;
            return this;
        }
        public String getPluginName() {
            return this.pluginName;
        }

        public ListPluginSupportKernelStatusResponseBodyList setSupport(Boolean support) {
            this.support = support;
            return this;
        }
        public Boolean getSupport() {
            return this.support;
        }

    }

}
