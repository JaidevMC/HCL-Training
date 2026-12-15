
package com.hcl.notificationlab.scope;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Scope;

@Component
@Scope("prototype")
public class PrototypeTracker {

    public PrototypeTracker() {
        System.out.println("PrototypeTracker object created!");
    }
}
