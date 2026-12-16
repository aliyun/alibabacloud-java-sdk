// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListPluginSupportKernelStatusRequest extends TeaModel {
    /**
     * <p>The kernel version of the operating system.</p>
     * 
     * <strong>example:</strong>
     * <p>4.18.0-553.34.1.el8_10.x86_64</p>
     */
    @NameInMap("Kernel")
    public String kernel;

    /**
     * <p>The operating system.</p>
     * 
     * <strong>example:</strong>
     * <p>rocky_linux</p>
     */
    @NameInMap("Os")
    public String os;

    public static ListPluginSupportKernelStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPluginSupportKernelStatusRequest self = new ListPluginSupportKernelStatusRequest();
        return TeaModel.build(map, self);
    }

    public ListPluginSupportKernelStatusRequest setKernel(String kernel) {
        this.kernel = kernel;
        return this;
    }
    public String getKernel() {
        return this.kernel;
    }

    public ListPluginSupportKernelStatusRequest setOs(String os) {
        this.os = os;
        return this;
    }
    public String getOs() {
        return this.os;
    }

}
