package com.faendir.awscdkkt.generated.interfaces.datasync

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.datasync.TaskReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTaskReference(initializer: @AwsCdkDsl TaskReference.Builder.() -> Unit = {}): TaskReference = TaskReference.Builder().apply(initializer).build()
