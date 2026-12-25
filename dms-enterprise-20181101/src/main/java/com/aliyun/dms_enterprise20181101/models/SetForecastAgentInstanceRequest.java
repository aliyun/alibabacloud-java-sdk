// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SetForecastAgentInstanceRequest extends TeaModel {
    /**
     * <p>The region where the data lake resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("DataRegion")
    public String dataRegion;

    /**
     * <p>The unique identifier of the database backup client for the destination server to be restored.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeUniBackupDatabase~~">DescribeUniBackupDatabase</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>v1dhf8mn8i298s</p>
     */
    @NameInMap("InstanceUuid")
    public String instanceUuid;

    public static SetForecastAgentInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        SetForecastAgentInstanceRequest self = new SetForecastAgentInstanceRequest();
        return TeaModel.build(map, self);
    }

    public SetForecastAgentInstanceRequest setDataRegion(String dataRegion) {
        this.dataRegion = dataRegion;
        return this;
    }
    public String getDataRegion() {
        return this.dataRegion;
    }

    public SetForecastAgentInstanceRequest setInstanceUuid(String instanceUuid) {
        this.instanceUuid = instanceUuid;
        return this;
    }
    public String getInstanceUuid() {
        return this.instanceUuid;
    }

}
