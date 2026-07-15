/*
 * Copyright (C) 2020-2021 TotalCross Global Mobile Platform Ltda.
 * SPDX-License-Identifier: MIT
 */

package ${'groupid'};

import totalcross.TotalCrossApplication;

public class Run${'artifactid'}Application {
    public static void main(String [] args) {
        String key = System.getenv("TOTALCROSS_ACTIVATION_KEY");
        if (key == null || key.isEmpty()) {
            TotalCrossApplication.run(${'artifactid'}.class);
        } else {
            TotalCrossApplication.run(${'artifactid'}.class, "/r", key);
        }
    }
}
