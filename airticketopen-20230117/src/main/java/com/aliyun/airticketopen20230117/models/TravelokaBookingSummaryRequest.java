// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBookingSummaryRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>T1</p>
     */
    @NameInMap("availabilityToken")
    public String availabilityToken;

    /**
     * <strong>example:</strong>
     * <p>BT1</p>
     */
    @NameInMap("bookingToken")
    public String bookingToken;

    /**
     * <strong>example:</strong>
     * <p>ON123456</p>
     */
    @NameInMap("issuanceId")
    public String issuanceId;

    /**
     * <strong>example:</strong>
     * <p>U1</p>
     */
    @NameInMap("uniqueId")
    public String uniqueId;

    public static TravelokaBookingSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBookingSummaryRequest self = new TravelokaBookingSummaryRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaBookingSummaryRequest setAvailabilityToken(String availabilityToken) {
        this.availabilityToken = availabilityToken;
        return this;
    }
    public String getAvailabilityToken() {
        return this.availabilityToken;
    }

    public TravelokaBookingSummaryRequest setBookingToken(String bookingToken) {
        this.bookingToken = bookingToken;
        return this;
    }
    public String getBookingToken() {
        return this.bookingToken;
    }

    public TravelokaBookingSummaryRequest setIssuanceId(String issuanceId) {
        this.issuanceId = issuanceId;
        return this;
    }
    public String getIssuanceId() {
        return this.issuanceId;
    }

    public TravelokaBookingSummaryRequest setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }
    public String getUniqueId() {
        return this.uniqueId;
    }

}
