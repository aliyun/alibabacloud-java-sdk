// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSaeMsgByPodListRequest extends TeaModel {
    /**
     * <p>The message language. Valid values:</p>
     * <ul>
     * <li>zh: Chinese.</li>
     * <li>en: English.</li>
     * </ul>
     * <p>Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The list of pod UIDs of the SAE instances to query. You can specify up to 50 pod UIDs.</p>
     */
    @NameInMap("PodIdList")
    public java.util.List<String> podIdList;

    public static DescribeSaeMsgByPodListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSaeMsgByPodListRequest self = new DescribeSaeMsgByPodListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSaeMsgByPodListRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeSaeMsgByPodListRequest setPodIdList(java.util.List<String> podIdList) {
        this.podIdList = podIdList;
        return this;
    }
    public java.util.List<String> getPodIdList() {
        return this.podIdList;
    }

}
