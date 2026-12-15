
package com.hcl.notificationlab.scope;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Scope;

@Component
@Scope("singleton")
public class ScopeTracker {

    public ScopeTracker() {
        System.out.println("ScopeTracker object created!");
    }
}
