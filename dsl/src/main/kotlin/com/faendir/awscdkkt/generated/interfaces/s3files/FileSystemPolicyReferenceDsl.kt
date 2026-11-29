package com.faendir.awscdkkt.generated.interfaces.s3files

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.s3files.FileSystemPolicyReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildFileSystemPolicyReference(initializer: @AwsCdkDsl FileSystemPolicyReference.Builder.() -> Unit = {}): FileSystemPolicyReference = FileSystemPolicyReference.Builder().apply(initializer).build()
