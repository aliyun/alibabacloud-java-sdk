// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class MarketingChannelDistribution extends TeaModel {
    /**
     * <p>The number of articles in the channel.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("ArticleCount")
    public Long articleCount;

    /**
     * <p>The content distribution channel.</p>
     * 
     * <strong>example:</strong>
     * <p>WEBSITE</p>
     */
    @NameInMap("Channel")
    public String channel;

    public static MarketingChannelDistribution build(java.util.Map<String, ?> map) throws Exception {
        MarketingChannelDistribution self = new MarketingChannelDistribution();
        return TeaModel.build(map, self);
    }

    public MarketingChannelDistribution setArticleCount(Long articleCount) {
        this.articleCount = articleCount;
        return this;
    }
    public Long getArticleCount() {
        return this.articleCount;
    }

    public MarketingChannelDistribution setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

}
