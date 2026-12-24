// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class DownloadGatewayProgramRequest extends TeaModel {
    /**
     * <p>The DG version.</p>
     * 
     * <strong>example:</strong>
     * <p>3.0</p>
     */
    @NameInMap("DgVersion")
    public String dgVersion;

    /**
     * <p>The operating system of the user.</p>
     * 
     * <strong>example:</strong>
     * <p>LINUX</p>
     */
    @NameInMap("UserOS")
    public String userOS;

    public static DownloadGatewayProgramRequest build(java.util.Map<String, ?> map) throws Exception {
        DownloadGatewayProgramRequest self = new DownloadGatewayProgramRequest();
        return TeaModel.build(map, self);
    }

    public DownloadGatewayProgramRequest setDgVersion(String dgVersion) {
        this.dgVersion = dgVersion;
        return this;
    }
    public String getDgVersion() {
        return this.dgVersion;
    }

    public DownloadGatewayProgramRequest setUserOS(String userOS) {
        this.userOS = userOS;
        return this;
    }
    public String getUserOS() {
        return this.userOS;
    }

}
