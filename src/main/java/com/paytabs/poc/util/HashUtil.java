
package com.paytabs.poc.util; import java.security.MessageDigest;
public class HashUtil{ public static String sha256Hex(String input){ try{ MessageDigest md = MessageDigest.getInstance("SHA-256"); byte[] bytes = md.digest(input.getBytes()); StringBuilder sb=new StringBuilder(); for(byte b:bytes) sb.append(String.format("%02x", b)); return sb.toString(); } catch(Exception e){ throw new RuntimeException(e); } } }
