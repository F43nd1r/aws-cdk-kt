package com.faendir.awscdkkt.generated.interfaces.s3files

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.s3files.FileSystemReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildFileSystemReference(initializer: @AwsCdkDsl FileSystemReference.Builder.() -> Unit = {}): FileSystemReference = FileSystemReference.Builder().apply(initializer).build()
