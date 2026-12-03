// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSpeedRequest extends TeaModel {
    /**
     * <p>The end time for statistics collection. If interval is set to DAY, statistics are collected by date, and the first 10 characters of the value must be in the yyyy-MM-dd format. If interval is set to HOUR, the value must be in the yyyy-MM-ddTHH:mm:ss format, with the date and time separated by the letter T.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-01-20T00:00:00</p>
     */
    @NameInMap("end")
    public String end;

    /**
     * <p>The statistical granularity. Valid values:</p>
     * <ul>
     * <li>DAY: Collects statistics by day.</li>
     * <li>HOUR: Collects statistics by hour.
     * Default value: DAY. The value is case-insensitive.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DAY</p>
     */
    @NameInMap("interval")
    public String interval;

    /**
     * <p>The start time for statistics collection. If interval is set to DAY, statistics are collected by date, and the first 10 characters of the value must be in the yyyy-MM-dd format. If interval is set to HOUR, the value must be in the yyyy-MM-ddTHH:mm:ss format, with the date and time separated by the letter T.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-01-01T00:00:00</p>
     */
    @NameInMap("start")
    public String start;

    public static GetSpeedRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSpeedRequest self = new GetSpeedRequest();
        return TeaModel.build(map, self);
    }

    public GetSpeedRequest setEnd(String end) {
        this.end = end;
        return this;
    }
    public String getEnd() {
        return this.end;
    }

    public GetSpeedRequest setInterval(String interval) {
        this.interval = interval;
        return this;
    }
    public String getInterval() {
        return this.interval;
    }

    public GetSpeedRequest setStart(String start) {
        this.start = start;
        return this;
    }
    public String getStart() {
        return this.start;
    }

}
