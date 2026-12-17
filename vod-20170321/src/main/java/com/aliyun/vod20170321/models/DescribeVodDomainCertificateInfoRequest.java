// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class DescribeVodDomainCertificateInfoRequest extends TeaModel {
    /**
     * <p>The accelerated domain name for ApsaraVideo VOD.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The internal version control parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>15682584300</p>
     */
    @NameInMap("HeraApiAutoVersion")
    public String heraApiAutoVersion;

    @NameInMap("OwnerId")
    public Long ownerId;

    public static DescribeVodDomainCertificateInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeVodDomainCertificateInfoRequest self = new DescribeVodDomainCertificateInfoRequest();
        return TeaModel.build(map, self);
    }

    public DescribeVodDomainCertificateInfoRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribeVodDomainCertificateInfoRequest setHeraApiAutoVersion(String heraApiAutoVersion) {
        this.heraApiAutoVersion = heraApiAutoVersion;
        return this;
    }
    public String getHeraApiAutoVersion() {
        return this.heraApiAutoVersion;
    }

    public DescribeVodDomainCertificateInfoRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

}
