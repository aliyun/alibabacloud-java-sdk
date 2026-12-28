// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWarningExportInfoRequest extends TeaModel {
    /**
     * <p>The ID of the export task.</p>
     * <blockquote>
     * <p>The <strong>ExportWarning</strong> operation is deprecated. Call the <a href="~~ExportRecord~~">ExportRecord</a> operation, set <strong>ExportType</strong> to <strong>exportHcWarning</strong> (system baseline risk list) to initiate the export, and use the returned <strong>Id</strong> as the value for this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>14356</p>
     */
    @NameInMap("ExportId")
    public Long exportId;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeWarningExportInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWarningExportInfoRequest self = new DescribeWarningExportInfoRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWarningExportInfoRequest setExportId(Long exportId) {
        this.exportId = exportId;
        return this;
    }
    public Long getExportId() {
        return this.exportId;
    }

    public DescribeWarningExportInfoRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
