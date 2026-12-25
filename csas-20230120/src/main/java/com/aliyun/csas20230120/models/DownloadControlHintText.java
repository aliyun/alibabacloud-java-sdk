// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class DownloadControlHintText extends TeaModel {
    @NameInMap("AlertContent")
    public String alertContent;

    @NameInMap("AlertTitle")
    public String alertTitle;

    public static DownloadControlHintText build(java.util.Map<String, ?> map) throws Exception {
        DownloadControlHintText self = new DownloadControlHintText();
        return TeaModel.build(map, self);
    }

    public DownloadControlHintText setAlertContent(String alertContent) {
        this.alertContent = alertContent;
        return this;
    }
    public String getAlertContent() {
        return this.alertContent;
    }

    public DownloadControlHintText setAlertTitle(String alertTitle) {
        this.alertTitle = alertTitle;
        return this;
    }
    public String getAlertTitle() {
        return this.alertTitle;
    }

}
